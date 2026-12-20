package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.TourPackage;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Response payload representing a tour package managed via admin endpoints.
 */
public record AdminTourPackageResponse(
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

    public static AdminTourPackageResponse fromDomain(TourPackage tourPackage) {
        return new AdminTourPackageResponse(
                tourPackage.getId(),
                tourPackage.getSlug(),
                tourPackage.getName(),
                tourPackage.getRegion(),
                tourPackage.getCategory(),
                tourPackage.getDurationDays(),
                tourPackage.getBasePriceUsd(),
                tourPackage.getSummary(),
                tourPackage.getDescription(),
                tourPackage.getHighlights(),
                tourPackage.getImageUrl(),
                tourPackage.getCreatedAt(),
                tourPackage.getUpdatedAt()
        );
    }
}
