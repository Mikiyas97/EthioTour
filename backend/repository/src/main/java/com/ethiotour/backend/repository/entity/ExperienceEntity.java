package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.Experience;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "experiences")
public class ExperienceEntity extends BaseCatalogEntity {

    @Column(name = "destination_id")
    private UUID destinationId;

    @Column(name = "duration_hours", nullable = false)
    private int durationHours;

    @Column(name = "price_usd", nullable = false, precision = 12, scale = 2)
    private BigDecimal priceUsd;

    @Column(name = "location_label", length = 180)
    private String locationLabel;

    @Column(name = "duration_label", length = 100)
    private String durationLabel;

    @Column(name = "best_time", length = 150)
    private String bestTime;

    @Column(name = "practical_info", columnDefinition = "TEXT")
    private String practicalInfo;

    @Column(nullable = false)
    private boolean featured;

    @Column(nullable = false)
    private boolean published = true;

    protected ExperienceEntity() {
    }

    public static ExperienceEntity fromDomain(Experience experience) {
        ExperienceEntity entity = new ExperienceEntity();
        entity.id = experience.id();
        entity.slug = experience.slug();
        entity.name = experience.name();
        entity.region = experience.region();
        entity.category = experience.category();
        entity.destinationId = experience.destinationId();
        entity.durationHours = experience.durationHours();
        entity.priceUsd = experience.priceUsd();
        entity.summary = experience.summary();
        entity.description = experience.description();
        entity.imageUrl = experience.imageUrl();
        entity.locationLabel = experience.locationLabel();
        entity.durationLabel = experience.durationLabel();
        entity.bestTime = experience.bestTime();
        entity.practicalInfo = experience.practicalInfo();
        entity.featured = experience.featured();
        entity.published = experience.published();
        entity.createdAt = experience.createdAt();
        entity.updatedAt = experience.updatedAt();
        return entity;
    }

    public Experience toDomain() {
        return new Experience(
                id,
                slug,
                name,
                region,
                category,
                destinationId,
                durationHours,
                priceUsd,
                summary,
                description,
                imageUrl,
                locationLabel != null ? locationLabel : region,
                durationLabel != null ? durationLabel : durationHours + " hours",
                bestTime,
                practicalInfo,
                featured,
                published,
                createdAt,
                updatedAt
        );
    }
}
