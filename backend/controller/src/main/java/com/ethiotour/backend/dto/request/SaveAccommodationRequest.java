package com.ethiotour.backend.dto.request;

import com.ethiotour.backend.domain.valueobject.HotelRoom;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record SaveAccommodationRequest(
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

        @NotBlank(message = "Accommodation type is required")
        @Size(max = 60)
        String accommodationType,

        @NotBlank(message = "Price tier is required")
        @Size(max = 40)
        String priceTier,

        BigDecimal nightlyRateUsd,

        @NotBlank(message = "Summary is required")
        @Size(max = 500)
        String summary,

        @NotBlank(message = "Description is required")
        String description,

        String imageUrl,
        List<UUID> destinationIds,
        String priceRangeDisplay,
        BigDecimal minPriceEtb,
        BigDecimal maxPriceEtb,
        BigDecimal rating,
        List<String> amenities,
        List<String> gallery,
        List<HotelRoom> rooms,
        Boolean featured,
        Boolean published
) {
}
