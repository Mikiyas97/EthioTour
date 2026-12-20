package com.ethiotour.backend.domain.model;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Framework-agnostic domain model representing curated homepage content and featured selections.
 */
public record SiteContent(
        UUID id,
        String heroTitle,
        String heroSubtitle,
        String heroImageUrl,
        List<UUID> featuredDestinationIds,
        List<UUID> featuredExperienceIds,
        List<UUID> featuredTourIds,
        List<UUID> featuredHotelIds,
        boolean promoEnabled,
        String promoTitle,
        String promoSubtitle,
        String promoTargetUrl,
        Instant updatedAt
) {
    public SiteContent {
        featuredDestinationIds = featuredDestinationIds == null ? List.of() : List.copyOf(featuredDestinationIds);
        featuredExperienceIds = featuredExperienceIds == null ? List.of() : List.copyOf(featuredExperienceIds);
        featuredTourIds = featuredTourIds == null ? List.of() : List.copyOf(featuredTourIds);
        featuredHotelIds = featuredHotelIds == null ? List.of() : List.copyOf(featuredHotelIds);
    }
}
