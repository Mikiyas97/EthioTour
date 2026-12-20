package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.service.TravelGuideAiClient.AiGuideReply;

public record TravelGuideAskResponse(String answer, String model, boolean fallbackUsed) {
    public static TravelGuideAskResponse fromReply(AiGuideReply reply) {
        return new TravelGuideAskResponse(reply.answer(), reply.model(), reply.fallbackUsed());
    }
}
