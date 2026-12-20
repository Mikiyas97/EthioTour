package com.ethiotour.backend.config;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.service.TravelGuideAiClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Google Gemini REST client for the Selam Travel Guide assistant.
 */
@Component
public class GeminiTravelGuideClient implements TravelGuideAiClient {

    private static final Logger log = LoggerFactory.getLogger(GeminiTravelGuideClient.class);
    private static final String DEFAULT_MODEL = "gemini-flash-latest";
    private static final String FALLBACK_MODEL = "gemini-flash-lite-latest";
    private static final String DEFAULT_BASE_URL = "https://generativelanguage.googleapis.com/v1beta";

    private static final String SYSTEM_INSTRUCTION =
            "You are Selam, the EthioTour Ethiopian Travel Guide assistant. "
                    + "Answer clearly, concisely, and accurately using the provided EthioTour catalog and guide notes. "
                    + "Highlight Ethiopian Local Time (LT/LC) conventions, best travel seasons, and practical safety tips when relevant.";

    private final GeminiProperties properties;
    private final RestClient restClient;

    public GeminiTravelGuideClient(GeminiProperties properties) {
        this.properties = properties;
        String baseUrl = (properties.baseUrl() == null || properties.baseUrl().isBlank())
                ? DEFAULT_BASE_URL
                : properties.baseUrl().trim();
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(Duration.ofSeconds(6));
        requestFactory.setReadTimeout(Duration.ofSeconds(15));
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .requestFactory(requestFactory)
                .build();
    }

    @Override
    public AiGuideReply askGuide(String question, List<ChatTurn> history, String contextSummary) {
        String primaryModel = (properties.model() == null || properties.model().isBlank())
                ? DEFAULT_MODEL
                : properties.model().trim();
        String apiKey = properties.apiKey();

        if (apiKey == null || apiKey.isBlank()) {
            return new AiGuideReply(buildUnconfiguredReply(question), primaryModel, true);
        }

        List<Map<String, Object>> contents = new ArrayList<>();
        if (history != null) {
            for (ChatTurn turn : history) {
                String geminiRole = ("assistant".equalsIgnoreCase(turn.role()) || "model".equalsIgnoreCase(turn.role()))
                        ? "model"
                        : "user";
                contents.add(Map.of(
                        "role", geminiRole,
                        "parts", List.of(Map.of("text", turn.text().trim()))
                ));
            }
        }
        contents.add(Map.of(
                "role", "user",
                "parts", List.of(Map.of("text", question))
        ));

        Map<String, Object> payload = Map.of(
                "systemInstruction", Map.of(
                        "parts", List.of(Map.of("text", SYSTEM_INSTRUCTION + "\n\nCONTEXT:\n" + contextSummary))
                ),
                "contents", contents
        );

        List<String> modelsToTry = primaryModel.equalsIgnoreCase(FALLBACK_MODEL)
                ? List.of(primaryModel)
                : List.of(primaryModel, FALLBACK_MODEL);

        for (String model : modelsToTry) {
            try {
                String text = callGemini(model, apiKey.trim(), payload);
                if (text != null && !text.isBlank()) {
                    return new AiGuideReply(text.trim(), model, false);
                }
            } catch (Exception ex) {
                log.warn("Gemini API call failed for model {} ({})", model, ex.getMessage());
            }
        }

        return new AiGuideReply(buildUnavailableReply(question), primaryModel, true);
    }

    @SuppressWarnings("unchecked")
    private String callGemini(String model, String apiKey, Map<String, Object> payload) {
        Map<String, Object> response = restClient.post()
                .uri("/models/{model}:generateContent", model)
                .header("x-goog-api-key", apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(payload)
                .retrieve()
                .body(Map.class);
        String text = extractCandidateText(response);
        if (text == null || text.isBlank()) {
            throw new DomainException(DomainErrorCode.INTERNAL_ERROR, "Gemini returned an empty response");
        }
        return text;
    }

    @SuppressWarnings("unchecked")
    private String extractCandidateText(Map<String, Object> response) {
        if (response == null) {
            return null;
        }
        Object candidatesObj = response.get("candidates");
        if (!(candidatesObj instanceof List<?> candidates) || candidates.isEmpty()) {
            return null;
        }
        Object firstObj = candidates.getFirst();
        if (!(firstObj instanceof Map<?, ?> first)) {
            return null;
        }
        Object contentObj = first.get("content");
        if (!(contentObj instanceof Map<?, ?> content)) {
            return null;
        }
        Object partsObj = content.get("parts");
        if (!(partsObj instanceof List<?> parts) || parts.isEmpty()) {
            return null;
        }
        Object firstPartObj = parts.getFirst();
        if (!(firstPartObj instanceof Map<?, ?> firstPart)) {
            return null;
        }
        Object textObj = firstPart.get("text");
        return textObj != null ? textObj.toString() : null;
    }

    private String buildUnconfiguredReply(String question) {
        return "Selam! Gemini live AI is not configured (set GEMINI_API_KEY to enable live Gemini responses). "
                + "Based on EthioTour travel guide notes for your question (\"" + question + "\"): "
                + "October–May is the peak dry season for Lalibela, Gondar, Simien Mountains, and Bale; "
                + "November–February is best for the Danakil Depression; and remember Ethiopian Local Time (1:00 LT = 7:00 AM).";
    }

    private String buildUnavailableReply(String question) {
        return "Selam! Live Gemini AI is temporarily busy right now, so here is grounded guidance for \""
                + question
                + "\": October–May is peak dry season across northern heritage routes (Lalibela, Gondar, Simien Mountains) "
                + "and Bale Mountains; November–February suits the Danakil Depression; and Ethiopian Local Time starts at dawn (1:00 LT = 7:00 AM).";
    }
}
