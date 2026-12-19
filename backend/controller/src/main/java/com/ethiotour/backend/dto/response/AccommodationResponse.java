package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.Accommodation;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Informational accommodation catalog listing returned to web and desktop clients.
 */
public record AccommodationResponse(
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

    public static AccommodationResponse fromDomain(Accommodation accommodation) {
        return new AccommodationResponse(
                accommodation.id(),
                accommodation.slug(),
                accommodation.name(),
                accommodation.region(),
                accommodation.category(),
                accommodation.accommodationType(),
                accommodation.priceTier(),
                accommodation.nightlyRateUsd(),
                accommodation.summary(),
                accommodation.description(),
                accommodation.imageUrl(),
                accommodation.createdAt(),
                accommodation.updatedAt()
        );
    }
}
