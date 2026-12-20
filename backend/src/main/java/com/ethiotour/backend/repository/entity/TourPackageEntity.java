package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.TourPackage;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "tour_packages")
public class TourPackageEntity extends BaseCatalogEntity {

    @Column(name = "duration_days", nullable = false)
    private int durationDays;

    @Column(name = "base_price_usd", nullable = false, precision = 12, scale = 2)
    private BigDecimal basePriceUsd;

    @Column(columnDefinition = "TEXT")
    private String highlights;

    protected TourPackageEntity() {
    }

    public static TourPackageEntity fromDomain(TourPackage tourPackage) {
        TourPackageEntity entity = new TourPackageEntity();
        entity.apply(
                tourPackage.getId(),
                tourPackage.getSlug(),
                tourPackage.getName(),
                tourPackage.getRegion(),
                tourPackage.getCategory(),
                tourPackage.getDurationDays(),
                tourPackage.getBasePriceUsd(),
                tourPackage.getSummary(),
                tourPackage.getDescription(),
                tourPackage.getHighlights(),
                tourPackage.getImageUrl(),
                tourPackage.getCreatedAt(),
                tourPackage.getUpdatedAt()
        );
        return entity;
    }

    public TourPackage toDomain() {
        return new TourPackage(
                id, slug, name, region, category, durationDays,
                basePriceUsd, summary, description, highlights, imageUrl, createdAt, updatedAt
        );
    }

    public void apply(
            UUID id,
            String slug,
            String name,
            String region,
            String category,
            int durationDays,
            BigDecimal basePriceUsd,
            String summary,
            String description,
            String highlights,
            String imageUrl,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id;
        this.slug = slug;
        this.name = name;
        this.region = region;
        this.category = category;
        this.durationDays = durationDays;
        this.basePriceUsd = basePriceUsd;
        this.summary = summary;
        this.description = description;
        this.highlights = highlights;
        this.imageUrl = imageUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public BigDecimal getBasePriceUsd() {
        return basePriceUsd;
    }

    public String getHighlights() {
        return highlights;
    }
}
