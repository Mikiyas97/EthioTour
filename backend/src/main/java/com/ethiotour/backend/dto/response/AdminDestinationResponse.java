package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.Destination;

import java.time.Instant;
import java.util.UUID;

/**
 * Response payload representing a destination managed via admin endpoints.
 */
public record AdminDestinationResponse(
        UUID id,
        String code,
        String slug,
        String name,
        String region,
        String category,
        String summary,
        String description,
        String highlights,
        String bestTimeToVisit,
        String imageUrl,
        boolean featured,
        Instant createdAt,
        Instant updatedAt
) {

    public static AdminDestinationResponse fromDomain(Destination destination) {
        return new AdminDestinationResponse(
                destination.getId(),
                destination.getCode(),
                destination.getSlug(),
                destination.getName(),
                destination.getRegion(),
                destination.getCategory(),
                destination.getSummary(),
                destination.getDescription(),
                destination.getHighlights(),
                destination.getBestTimeToVisit(),
                destination.getImageUrl(),
                destination.isFeatured(),
                destination.getCreatedAt(),
                destination.getUpdatedAt()
        );
    }
}
