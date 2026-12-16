package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.valueobject.TourItineraryDay;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record SaveTourPackageRequest(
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

        @Min(1)
        int durationDays,

        BigDecimal basePriceUsd,
        BigDecimal pricePerPersonEtb,

        @NotBlank(message = "Summary is required")
        @Size(max = 500)
        String summary,

        @NotBlank(message = "Description is required")
        String description,

        String highlights,
        String imageUrl,
        String durationLabel,
        String difficulty,
        List<UUID> destinationIds,
        List<String> inclusions,
        List<String> exclusions,
        List<TourItineraryDay> itinerary,
        Boolean featured,
        Boolean published
) {
}
