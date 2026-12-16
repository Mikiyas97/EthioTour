package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.Experience;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Public experience catalog item returned to web and desktop clients.
 */
public record ExperienceResponse(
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
        String locationLabel,
        String durationLabel,
        String bestTime,
        String practicalInfo,
        boolean featured,
        boolean published,
        Instant createdAt,
        Instant updatedAt
) {

    public static ExperienceResponse fromDomain(Experience experience) {
        return new ExperienceResponse(
                experience.id(),
                experience.slug(),
                experience.name(),
                experience.region(),
                experience.category(),
                experience.destinationId(),
                experience.durationHours(),
                experience.priceUsd(),
                experience.summary(),
                experience.description(),
                experience.imageUrl(),
                experience.locationLabel(),
                experience.durationLabel(),
                experience.bestTime(),
                experience.practicalInfo(),
                experience.featured(),
                experience.published(),
                experience.createdAt(),
                experience.updatedAt()
        );
    }
}
