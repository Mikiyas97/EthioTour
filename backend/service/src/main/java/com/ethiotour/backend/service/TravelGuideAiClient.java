package com.ethiotour.backend.service;

/**
 * Boundary for AI-powered Ethiopia travel guide responses (implemented via Gemini API).
 */
public interface TravelGuideAiClient {

    AiGuideReply askGuide(String question, String contextSummary);

    record AiGuideReply(String answer, String model, boolean fallbackUsed) {
    }
}
