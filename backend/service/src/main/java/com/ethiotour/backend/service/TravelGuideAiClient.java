package com.ethiotour.backend.service;

import java.util.List;

/**
 * Boundary for AI-powered Ethiopia travel guide responses (implemented via Gemini API).
 */
public interface TravelGuideAiClient {

    AiGuideReply askGuide(String question, List<ChatTurn> history, String contextSummary);

    record ChatTurn(String role, String text) {
    }

    record AiGuideReply(String answer, String model, boolean fallbackUsed) {
    }
}
