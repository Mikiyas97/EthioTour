package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.TourPackage;
import com.ethiotour.backend.domain.valueobject.TourItineraryDay;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Tour package catalog item returned to web and desktop clients.
 */
public record TourPackageResponse(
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

    public static TourPackageResponse fromDomain(TourPackage tourPackage) {
        return new TourPackageResponse(
                tourPackage.id(),
                tourPackage.slug(),
                tourPackage.name(),
                tourPackage.region(),
                tourPackage.category(),
                tourPackage.durationDays(),
                tourPackage.basePriceUsd(),
                tourPackage.summary(),
                tourPackage.description(),
                tourPackage.highlights(),
                tourPackage.imageUrl(),
                tourPackage.durationLabel(),
                tourPackage.effectivePricePerPersonEtb(),
                tourPackage.difficulty(),
                tourPackage.destinationIds(),
                tourPackage.inclusions(),
                tourPackage.exclusions(),
                tourPackage.itinerary(),
                tourPackage.featured(),
                tourPackage.published(),
                tourPackage.createdAt(),
                tourPackage.updatedAt()
        );
    }
}
