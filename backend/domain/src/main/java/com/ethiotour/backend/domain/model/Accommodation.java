package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.valueobject.HotelRoom;
import com.ethiotour.backend.domain.valueobject.PackagePricingCalculator;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Framework-agnostic domain model representing accommodation listings and room options.
 */
public record Accommodation(
        UUID id,
        String slug,
        String name,
        String region,
        String category,
        String accommodationType,
        String priceTier,
        BigDecimal nightlyRateUsd,
        String summary,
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
        boolean featured,
        boolean published,
        Instant createdAt,
        Instant updatedAt
) {

    public Accommodation(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            String accommodationType,
            String priceTier,
            BigDecimal nightlyRateUsd,
            String summary,
            String description,
            String imageUrl,
            Instant createdAt,
            Instant updatedAt
    ) {
        this(
                id, slug, name, region, category, accommodationType, priceTier,
                nightlyRateUsd, summary, description, imageUrl,
                List.of(),
                null,
                nightlyRateUsd != null
                        ? nightlyRateUsd.multiply(PackagePricingCalculator.DEFAULT_USD_TO_ETB_RATE)
                        : BigDecimal.ZERO,
                nightlyRateUsd != null
                        ? nightlyRateUsd.multiply(PackagePricingCalculator.DEFAULT_USD_TO_ETB_RATE)
                        : BigDecimal.ZERO,
                new BigDecimal("4.5"),
                List.of(),
                imageUrl != null && !imageUrl.isBlank() ? List.of(imageUrl) : List.of(),
                List.of(),
                false, true, createdAt, updatedAt
        );
    }

    public Accommodation {
        destinationIds = destinationIds == null ? List.of() : List.copyOf(destinationIds);
        amenities = amenities == null ? List.of() : List.copyOf(amenities);
        gallery = (gallery == null || gallery.isEmpty())
                ? (imageUrl != null && !imageUrl.isBlank() ? List.of(imageUrl) : List.of())
                : List.copyOf(gallery);
        rooms = rooms == null ? List.of() : List.copyOf(rooms);
    }
}
