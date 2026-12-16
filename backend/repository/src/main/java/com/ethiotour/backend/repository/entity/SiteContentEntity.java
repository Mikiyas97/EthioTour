package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.SiteContent;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "site_content")
public class SiteContentEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "hero_title", nullable = false, length = 255)
    private String heroTitle;

    @Column(name = "hero_subtitle", nullable = false, length = 500)
    private String heroSubtitle;

    @Column(name = "hero_image_url", length = 500)
    private String heroImageUrl;

    @Column(name = "featured_destination_ids", columnDefinition = "TEXT")
    private String featuredDestinationIds;

    @Column(name = "featured_experience_ids", columnDefinition = "TEXT")
    private String featuredExperienceIds;

    @Column(name = "featured_tour_ids", columnDefinition = "TEXT")
    private String featuredTourIds;

    @Column(name = "featured_hotel_ids", columnDefinition = "TEXT")
    private String featuredHotelIds;

    @Column(name = "promo_enabled", nullable = false)
    private boolean promoEnabled;

    @Column(name = "promo_title", length = 200)
    private String promoTitle;

    @Column(name = "promo_subtitle", length = 500)
    private String promoSubtitle;

    @Column(name = "promo_target_url", length = 255)
    private String promoTargetUrl;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected SiteContentEntity() {
    }

    public static SiteContentEntity fromDomain(SiteContent content) {
        SiteContentEntity entity = new SiteContentEntity();
        entity.id = content.id();
        entity.heroTitle = content.heroTitle();
        entity.heroSubtitle = content.heroSubtitle();
        entity.heroImageUrl = content.heroImageUrl();
        entity.featuredDestinationIds = EntityCodec.joinUuids(content.featuredDestinationIds());
        entity.featuredExperienceIds = EntityCodec.joinUuids(content.featuredExperienceIds());
        entity.featuredTourIds = EntityCodec.joinUuids(content.featuredTourIds());
        entity.featuredHotelIds = EntityCodec.joinUuids(content.featuredHotelIds());
        entity.promoEnabled = content.promoEnabled();
        entity.promoTitle = content.promoTitle();
        entity.promoSubtitle = content.promoSubtitle();
        entity.promoTargetUrl = content.promoTargetUrl();
        entity.updatedAt = content.updatedAt();
        return entity;
    }

    public SiteContent toDomain() {
        return new SiteContent(
                id,
                heroTitle,
                heroSubtitle,
                heroImageUrl,
                EntityCodec.splitUuids(featuredDestinationIds),
                EntityCodec.splitUuids(featuredExperienceIds),
                EntityCodec.splitUuids(featuredTourIds),
                EntityCodec.splitUuids(featuredHotelIds),
                promoEnabled,
                promoTitle,
                promoSubtitle,
                promoTargetUrl,
                updatedAt
        );
    }
}
