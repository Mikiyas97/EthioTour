package com.ethiotour.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.UUID;

public record UpdateSiteContentRequest(
        @NotBlank(message = "Hero title is required")
        @Size(max = 255)
        String heroTitle,

        @NotBlank(message = "Hero subtitle is required")
        @Size(max = 500)
        String heroSubtitle,

        @Size(max = 500)
        String heroImageUrl,

        List<UUID> featuredDestinationIds,
        List<UUID> featuredExperienceIds,
        List<UUID> featuredTourIds,
        List<UUID> featuredHotelIds,
        PromoBannerRequest promoBanner
) {
    public record PromoBannerRequest(boolean enabled, String title, String subtitle, String targetUrl) {
    }
}
