package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.Accommodation;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Response payload representing an accommodation managed via admin endpoints.
 */
public record AdminAccommodationResponse(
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

    public static AdminAccommodationResponse fromDomain(Accommodation accommodation) {
        return new AdminAccommodationResponse(
                accommodation.getId(),
                accommodation.getSlug(),
                accommodation.getName(),
                accommodation.getRegion(),
                accommodation.getCategory(),
                accommodation.getAccommodationType(),
                accommodation.getPriceTier(),
                accommodation.getNightlyRateUsd(),
                accommodation.getSummary(),
                accommodation.getDescription(),
                accommodation.getImageUrl(),
                accommodation.getCreatedAt(),
                accommodation.getUpdatedAt()
        );
    }
}
