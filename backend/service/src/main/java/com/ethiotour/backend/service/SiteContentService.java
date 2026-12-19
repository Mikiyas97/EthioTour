package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.SiteContent;
import com.ethiotour.backend.service.repository.SiteContentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Coordinates public reading and administrative updates of homepage site content.
 */
@Service
public class SiteContentService {

    private static final UUID DEFAULT_CONTENT_ID = UUID.fromString("00000000-0000-0000-0009-000000000001");

    private final SiteContentRepository siteContentRepository;

    public SiteContentService(SiteContentRepository siteContentRepository) {
        this.siteContentRepository = siteContentRepository;
    }

    @Transactional(readOnly = true)
    public SiteContent getCurrent() {
        return siteContentRepository.findCurrent().orElseGet(() -> new SiteContent(
                DEFAULT_CONTENT_ID,
                "Discover Ethiopia, From Ancient Stone to Living Highlands",
                "Explore historic destinations, local cultural experiences, curated tour circuits, and highland lodges across Ethiopia.",
                "/images/simien-mountains.jpg",
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                true,
                "Timket & Dry Season Planning",
                "Explore northern circuits and Bale highlands during peak dry-season visibility (October – May).",
                "/tours",
                Instant.now()
        ));
    }

    @Transactional
    public SiteContent update(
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
            String promoTargetUrl
    ) {
        if (heroTitle == null || heroTitle.isBlank() || heroSubtitle == null || heroSubtitle.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Hero title and subtitle are required");
        }
        SiteContent existing = getCurrent();
        SiteContent updated = new SiteContent(
                existing.id(),
                heroTitle.trim(),
                heroSubtitle.trim(),
                heroImageUrl != null && !heroImageUrl.isBlank() ? heroImageUrl.trim() : existing.heroImageUrl(),
                limit(featuredDestinationIds, 6),
                limit(featuredExperienceIds, 3),
                limit(featuredTourIds, 3),
                limit(featuredHotelIds, 4),
                promoEnabled,
                promoTitle != null ? promoTitle.trim() : null,
                promoSubtitle != null ? promoSubtitle.trim() : null,
                promoTargetUrl != null && !promoTargetUrl.isBlank() ? promoTargetUrl.trim() : "/tours",
                Instant.now()
        );
        return siteContentRepository.save(updated);
    }

    private List<UUID> limit(List<UUID> ids, int max) {
        if (ids == null || ids.isEmpty()) {
            return List.of();
        }
        return ids.stream().distinct().limit(max).toList();
    }
}
