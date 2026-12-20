package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.Experience;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Response payload representing an experience managed via admin endpoints.
 */
public record AdminExperienceResponse(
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

    public static AdminExperienceResponse fromDomain(Experience experience) {
        return new AdminExperienceResponse(
                experience.getId(),
                experience.getSlug(),
                experience.getName(),
                experience.getRegion(),
                experience.getCategory(),
                experience.getDestinationId(),
                experience.getDurationHours(),
                experience.getPriceUsd(),
                experience.getSummary(),
                experience.getDescription(),
                experience.getImageUrl(),
                experience.getCreatedAt(),
                experience.getUpdatedAt()
        );
    }
}
