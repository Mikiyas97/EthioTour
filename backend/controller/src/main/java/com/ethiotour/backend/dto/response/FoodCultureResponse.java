package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.FoodCultureItem;

import java.time.Instant;
import java.util.UUID;

/**
 * Public food and culture catalog item returned to web and desktop clients.
 */
public record FoodCultureResponse(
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

    public static FoodCultureResponse fromDomain(FoodCultureItem item) {
        return new FoodCultureResponse(
                item.id(),
                item.slug(),
                item.name(),
                item.region(),
                item.category(),
                item.itemType(),
                item.summary(),
                item.description(),
                item.imageUrl(),
                item.createdAt(),
                item.updatedAt()
        );
    }
}
