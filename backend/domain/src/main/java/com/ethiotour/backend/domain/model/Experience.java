package com.ethiotour.backend.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Framework-agnostic domain model representing a public tourism experience.
 */
public record Experience(
        UUID id,
        String slug,
        String name,
        String region,
        String category,
        UUID destinationId,
        int durationHours,
        BigDecimal priceUsd,
        String summary,
        String description,
        String imageUrl,
        Instant createdAt,
        Instant updatedAt
) {
}
