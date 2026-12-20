package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.SiteContent;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record SiteContentResponse(
        UUID id,
        String heroTitle,
        String heroSubtitle,
        String heroImageUrl,
        List<UUID> featuredDestinationIds,
        List<UUID> featuredExperienceIds,
        List<UUID> featuredTourIds,
        List<UUID> featuredHotelIds,
        PromoBannerResponse promoBanner,
        Instant updatedAt
) {

    public static SiteContentResponse fromDomain(SiteContent content) {
        return new SiteContentResponse(
                content.id(),
                content.heroTitle(),
                content.heroSubtitle(),
                content.heroImageUrl(),
                content.featuredDestinationIds(),
                content.featuredExperienceIds(),
                content.featuredTourIds(),
                content.featuredHotelIds(),
                new PromoBannerResponse(
                        content.promoEnabled(),
                        content.promoTitle(),
                        content.promoSubtitle(),
                        content.promoTargetUrl()
                ),
                content.updatedAt()
        );
    }

    public record PromoBannerResponse(boolean enabled, String title, String subtitle, String targetUrl) {
    }
}
