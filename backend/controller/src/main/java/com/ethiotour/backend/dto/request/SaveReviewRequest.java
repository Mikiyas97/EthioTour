package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.enums.ContentType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record SaveReviewRequest(
        @NotNull(message = "Content type is required")
        ContentType contentType,

        @NotNull(message = "Content ID is required")
        UUID contentId,

        @Min(value = 1, message = "Rating must be at least 1")
        @Max(value = 5, message = "Rating must not exceed 5")
        int rating,

        @NotBlank(message = "Comment is required")
        @Size(max = 2000, message = "Comment must not exceed 2000 characters")
        String comment
) {
}
