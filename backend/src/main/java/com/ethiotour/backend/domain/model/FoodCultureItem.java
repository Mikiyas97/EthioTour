package com.ethiotour.backend.domain.model;

import java.time.Instant;
import java.util.UUID;

/**
 * Framework-agnostic domain model representing an Ethiopian culinary or cultural item.
 */
public record FoodCultureItem(
        UUID id,
        String slug,
        String name,
        String region,
        String category,
        String itemType,
        String summary,
        String description,
        String imageUrl,
        Instant createdAt,
        Instant updatedAt
) {
}
