package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.FoodCulture;

import java.time.Instant;
import java.util.UUID;

/**
 * Response payload representing a food and culture item managed via admin endpoints.
 */
public record AdminFoodCultureResponse(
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

    public static AdminFoodCultureResponse fromDomain(FoodCulture item) {
        return new AdminFoodCultureResponse(
                item.getId(),
                item.getSlug(),
                item.getName(),
                item.getRegion(),
                item.getCategory(),
                item.getItemType(),
                item.getSummary(),
                item.getDescription(),
                item.getImageUrl(),
                item.getCreatedAt(),
                item.getUpdatedAt()
        );
    }
}
