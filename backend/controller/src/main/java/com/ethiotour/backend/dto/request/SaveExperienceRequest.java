package com.ethiotour.backend.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

public record SaveExperienceRequest(
        @NotBlank(message = "Slug is required")
        @Size(max = 150)
        @Pattern(regexp = "^[A-Za-z0-9]+(?:-[A-Za-z0-9]+)*$", message = "Slug must contain only letters, numbers, and hyphens")
        String slug,

        @NotBlank(message = "Name is required")
        @Size(max = 180)
        String name,

        @NotBlank(message = "Region is required")
        @Size(max = 100)
        String region,

        @NotBlank(message = "Category is required")
        @Size(max = 80)
        String category,

        UUID destinationId,

        @Min(1)
        int durationHours,

        BigDecimal priceUsd,

        @NotBlank(message = "Summary is required")
        @Size(max = 500)
        String summary,

        @NotBlank(message = "Description is required")
        String description,

        @Size(max = 500)
        String imageUrl,

        String locationLabel,
        String durationLabel,
        String bestTime,
        String practicalInfo,
        Boolean featured,
        Boolean published
) {
}
