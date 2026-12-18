package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.Destination;

import java.util.UUID;

/**
 * Compact destination projection returned by collection listing endpoints.
 */
public record DestinationSummaryDto(
        UUID id,
        String code,
        String slug,
        String name,
        String region,
        String category,
        String summary,
        String imageUrl,
        boolean featured
) {

    public static DestinationSummaryDto fromDomain(Destination destination) {
        return new DestinationSummaryDto(
                destination.getId(),
                destination.getCode(),
                destination.getSlug(),
                destination.getName(),
                destination.getRegion(),
                destination.getCategory(),
                destination.getSummary(),
                destination.getImageUrl(),
                destination.isFeatured()
        );
    }
}
