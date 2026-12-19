package com.ethiotour.backend.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Framework-agnostic domain model representing informational accommodation listings.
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
        Instant createdAt,
        Instant updatedAt
) {
}
