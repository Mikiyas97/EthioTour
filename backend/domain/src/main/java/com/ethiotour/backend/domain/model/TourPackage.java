package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.valueobject.PackagePricingCalculator;
import com.ethiotour.backend.domain.valueobject.TourItineraryDay;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Framework-agnostic domain model representing a multi-day tour package.
 */
public record TourPackage(
        UUID id,
        String slug,
        String name,
        String region,
        String category,
        int durationDays,
        BigDecimal basePriceUsd,
        String summary,
        String description,
        String highlights,
        String imageUrl,
        String durationLabel,
        BigDecimal pricePerPersonEtb,
        String difficulty,
        List<UUID> destinationIds,
        List<String> inclusions,
        List<String> exclusions,
        List<TourItineraryDay> itinerary,
        boolean featured,
        boolean published,
        Instant createdAt,
        Instant updatedAt
) {

    public TourPackage(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            int durationDays,
            BigDecimal basePriceUsd,
            String summary,
            String description,
            String highlights,
            String imageUrl,
            Instant createdAt,
            Instant updatedAt
    ) {
        this(
                id, slug, name, region, category, durationDays, basePriceUsd,
                summary, description, highlights, imageUrl,
                durationDays + " Days",
                basePriceUsd != null
                        ? basePriceUsd.multiply(PackagePricingCalculator.DEFAULT_USD_TO_ETB_RATE)
                        : BigDecimal.ZERO,
                "Moderate",
                List.of(), List.of(), List.of(), List.of(),
                false, true, createdAt, updatedAt
        );
    }

    public TourPackage {
        destinationIds = destinationIds == null ? List.of() : List.copyOf(destinationIds);
        inclusions = inclusions == null ? List.of() : List.copyOf(inclusions);
        exclusions = exclusions == null ? List.of() : List.copyOf(exclusions);
        itinerary = itinerary == null ? List.of() : List.copyOf(itinerary);
    }

    public BigDecimal effectivePricePerPersonEtb() {
        if (pricePerPersonEtb != null && pricePerPersonEtb.compareTo(BigDecimal.ZERO) > 0) {
            return pricePerPersonEtb;
        }
        return basePriceUsd != null
                ? basePriceUsd.multiply(PackagePricingCalculator.DEFAULT_USD_TO_ETB_RATE)
                : BigDecimal.ZERO;
    }
}
