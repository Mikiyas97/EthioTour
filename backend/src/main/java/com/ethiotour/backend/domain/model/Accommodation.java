package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.valueobject.CatalogSlug;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.UUID;

/**
 * Framework-independent domain model for an accommodation catalog entry.
 */
public class Accommodation {

    private final UUID id;
    private String slug;
    private String name;
    private String region;
    private String category;
    private String accommodationType;
    private String priceTier;
    private BigDecimal nightlyRateUsd;
    private String summary;
    private String description;
    private String imageUrl;
    private final Instant createdAt;
    private Instant updatedAt;

    public Accommodation(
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
        Instant now = Instant.now();
        this.id = id != null ? id : UUID.randomUUID();
        this.slug = CatalogSlug.normalizeAndValidate(slug);
        this.name = CatalogSlug.normalizeRequiredText(name, "Name", 180);
        this.region = CatalogSlug.normalizeRequiredText(region, "Region", 100);
        this.category = CatalogSlug.normalizeRequiredText(category, "Category", 80);
        this.accommodationType = CatalogSlug.normalizeRequiredText(accommodationType, "Accommodation type", 60);
        this.priceTier = CatalogSlug.normalizeRequiredText(priceTier, "Price tier", 40);
        this.nightlyRateUsd = normalizeNonNegativeRate(nightlyRateUsd);
        this.summary = CatalogSlug.normalizeRequiredText(summary, "Summary", 500);
        this.description = CatalogSlug.normalizeRequiredText(description, "Description", 0);
        this.imageUrl = CatalogSlug.normalizeOptionalText(imageUrl, "Image URL", 500);
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static Accommodation create(
            String slug,
            String name,
            String region,
            String category,
            String accommodationType,
            String priceTier,
            BigDecimal nightlyRateUsd,
            String summary,
            String description,
            String imageUrl
    ) {
        Instant now = Instant.now();
        return new Accommodation(
                UUID.randomUUID(), slug, name, region, category,
                accommodationType, priceTier, nightlyRateUsd, summary, description, imageUrl, now, now
        );
    }

    public void update(
            String slug,
            String name,
            String region,
            String category,
            String accommodationType,
            String priceTier,
            BigDecimal nightlyRateUsd,
            String summary,
            String description,
            String imageUrl
    ) {
        this.slug = CatalogSlug.normalizeAndValidate(slug);
        this.name = CatalogSlug.normalizeRequiredText(name, "Name", 180);
        this.region = CatalogSlug.normalizeRequiredText(region, "Region", 100);
        this.category = CatalogSlug.normalizeRequiredText(category, "Category", 80);
        this.accommodationType = CatalogSlug.normalizeRequiredText(accommodationType, "Accommodation type", 60);
        this.priceTier = CatalogSlug.normalizeRequiredText(priceTier, "Price tier", 40);
        this.nightlyRateUsd = normalizeNonNegativeRate(nightlyRateUsd);
        this.summary = CatalogSlug.normalizeRequiredText(summary, "Summary", 500);
        this.description = CatalogSlug.normalizeRequiredText(description, "Description", 0);
        this.imageUrl = CatalogSlug.normalizeOptionalText(imageUrl, "Image URL", 500);
        this.updatedAt = Instant.now();
    }

    private static BigDecimal normalizeNonNegativeRate(BigDecimal value) {
        if (value == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Nightly rate USD is required");
        }
        if (value.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Nightly rate USD must not be negative");
        }
        return value.setScale(2, RoundingMode.HALF_UP);
    }

    public UUID getId() {
        return id;
    }

    public String getSlug() {
        return slug;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public String getCategory() {
        return category;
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

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
