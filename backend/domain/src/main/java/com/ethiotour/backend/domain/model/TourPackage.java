package com.ethiotour.backend.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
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
        Instant createdAt,
        Instant updatedAt
) {
}
