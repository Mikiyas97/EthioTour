package com.ethiotour.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.List;

/**
 * Request payload for updating an existing tourism destination as an administrator.
 */
public record UpdateDestinationRequest(
        @NotBlank(message = "Code is required")
        @Size(max = 32, message = "Code must not exceed 32 characters")
        String code,

        @NotBlank(message = "Slug is required")
        @Size(max = 150, message = "Slug must not exceed 150 characters")
        @Pattern(regexp = "^[A-Za-z0-9]+(?:-[A-Za-z0-9]+)*$", message = "Slug must contain only letters, numbers, and hyphens")
        String slug,

        @NotBlank(message = "Name is required")
        @Size(max = 180, message = "Name must not exceed 180 characters")
        String name,

        @NotBlank(message = "Region is required")
        @Size(max = 100, message = "Region must not exceed 100 characters")
        String region,

        @NotBlank(message = "Category is required")
        @Size(max = 80, message = "Category must not exceed 80 characters")
        String category,

        @NotBlank(message = "Summary is required")
        @Size(max = 500, message = "Summary must not exceed 500 characters")
        String summary,

        @NotBlank(message = "Description is required")
        String description,

        List<@NotBlank(message = "Highlight entries must not be blank") @Size(max = 120, message = "Each highlight must not exceed 120 characters") String> highlights,

        @Size(max = 150, message = "Best time to visit must not exceed 150 characters")
        String bestTimeToVisit,

        @Size(max = 500, message = "Image URL must not exceed 500 characters")
        String imageUrl,

        Boolean featured,
        List<String> categories,
        String culturalNote,
        String safetyGuideline,
        String ticketPriceRaw,
        BigDecimal entryFeeEtb,
        String openingHoursRaw,
        String openingHoursDisplay,
        List<String> gallery,
        Boolean unesco,
        Boolean published
) {
}
