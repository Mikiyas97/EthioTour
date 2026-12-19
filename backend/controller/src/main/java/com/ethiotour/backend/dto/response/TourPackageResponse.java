package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.TourPackage;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Public tour package catalog item returned to web and desktop clients.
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
                tourPackage.createdAt(),
                tourPackage.updatedAt()
        );
    }
}
