package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.Experience;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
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

    protected ExperienceEntity() {
    }

    public static ExperienceEntity fromDomain(Experience experience) {
        ExperienceEntity entity = new ExperienceEntity();
        entity.apply(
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
        return entity;
    }

    public Experience toDomain() {
        return new Experience(
                id, slug, name, region, category, destinationId,
                durationHours, priceUsd, summary, description, imageUrl, createdAt, updatedAt
        );
    }

    public void apply(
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
        this.id = id;
        this.slug = slug;
        this.name = name;
        this.region = region;
        this.category = category;
        this.destinationId = destinationId;
        this.durationHours = durationHours;
        this.priceUsd = priceUsd;
        this.summary = summary;
        this.description = description;
        this.imageUrl = imageUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getDestinationId() {
        return destinationId;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public BigDecimal getPriceUsd() {
        return priceUsd;
    }
}
