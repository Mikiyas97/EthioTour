package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.Accommodation;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "accommodations")
public class AccommodationEntity extends BaseCatalogEntity {

    @Column(name = "accommodation_type", nullable = false, length = 60)
    private String accommodationType;

    @Column(name = "price_tier", nullable = false, length = 40)
    private String priceTier;

    @Column(name = "nightly_rate_usd", nullable = false, precision = 12, scale = 2)
    private BigDecimal nightlyRateUsd;

    protected AccommodationEntity() {
    }

    public static AccommodationEntity fromDomain(Accommodation accommodation) {
        AccommodationEntity entity = new AccommodationEntity();
        entity.apply(
                accommodation.getId(),
                accommodation.getSlug(),
                accommodation.getName(),
                accommodation.getRegion(),
                accommodation.getCategory(),
                accommodation.getAccommodationType(),
                accommodation.getPriceTier(),
                accommodation.getNightlyRateUsd(),
                accommodation.getSummary(),
                accommodation.getDescription(),
                accommodation.getImageUrl(),
                accommodation.getCreatedAt(),
                accommodation.getUpdatedAt()
        );
        return entity;
    }

    public Accommodation toDomain() {
        return new Accommodation(
                id, slug, name, region, category,
                accommodationType, priceTier, nightlyRateUsd, summary, description, imageUrl, createdAt, updatedAt
        );
    }

    public void apply(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            String accommodationType,
            String priceTier,
            BigDecimal nightlyRateUsd,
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
        this.accommodationType = accommodationType;
        this.priceTier = priceTier;
        this.nightlyRateUsd = nightlyRateUsd;
        this.summary = summary;
        this.description = description;
        this.imageUrl = imageUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getAccommodationType() {
        return accommodationType;
    }

    public String getPriceTier() {
        return priceTier;
    }

    public BigDecimal getNightlyRateUsd() {
        return nightlyRateUsd;
    }
}
