package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.Destination;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Full destination detail projection returned by single-destination lookup endpoints.
 */
public record DestinationDetailDto(
        UUID id,
        String code,
        String slug,
        String name,
        String region,
        String category,
        String summary,
        String description,
        List<String> highlights,
        String bestTimeToVisit,
        String imageUrl,
        boolean featured,
        Instant createdAt,
        Instant updatedAt
) {

    public static DestinationDetailDto fromDomain(Destination destination) {
        return new DestinationDetailDto(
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
