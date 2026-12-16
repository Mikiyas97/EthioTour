package com.ethiotour.backend.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public record TravelGuideAskRequest(
        @NotBlank(message = "Question is required")
        @Size(max = 1000, message = "Question must not exceed 1000 characters")
        String question,
        @Size(max = 20, message = "History must not exceed 20 turns")
        List<@Valid ChatTurnRequest> history
) {
    public record ChatTurnRequest(
            @NotBlank(message = "Role is required")
            String role,
            @NotBlank(message = "Text is required")
            @Size(max = 4000, message = "History message must not exceed 4000 characters")
            String text
    ) {
    }
}
