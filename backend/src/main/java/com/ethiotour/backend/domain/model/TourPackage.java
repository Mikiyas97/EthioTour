package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.valueobject.CatalogSlug;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.UUID;

/**
 * Framework-independent domain model for a multi-day tour package catalog entry.
 */
public class TourPackage {

    private final UUID id;
    private String slug;
    private String name;
    private String region;
    private String category;
    private int durationDays;
    private BigDecimal basePriceUsd;
    private String summary;
    private String description;
    private String highlights;
    private String imageUrl;
    private final Instant createdAt;
    private Instant updatedAt;

    public TourPackage(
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
        Instant now = Instant.now();
        this.id = id != null ? id : UUID.randomUUID();
        this.slug = CatalogSlug.normalizeAndValidate(slug);
        this.name = CatalogSlug.normalizeRequiredText(name, "Name", 180);
        this.region = CatalogSlug.normalizeRequiredText(region, "Region", 100);
        this.category = CatalogSlug.normalizeRequiredText(category, "Category", 80);
        this.durationDays = validatePositiveInt(durationDays, "Duration days");
        this.basePriceUsd = normalizeNonNegativePrice(basePriceUsd, "Base price USD");
        this.summary = CatalogSlug.normalizeRequiredText(summary, "Summary", 500);
        this.description = CatalogSlug.normalizeRequiredText(description, "Description", 0);
        this.highlights = CatalogSlug.normalizeOptionalText(highlights, "Highlights", 0);
        this.imageUrl = CatalogSlug.normalizeOptionalText(imageUrl, "Image URL", 500);
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static TourPackage create(
            String slug,
            String name,
            String region,
            String category,
            int durationDays,
            BigDecimal basePriceUsd,
            String summary,
            String description,
            String highlights,
            String imageUrl
    ) {
        Instant now = Instant.now();
        return new TourPackage(
                UUID.randomUUID(), slug, name, region, category, durationDays,
                basePriceUsd, summary, description, highlights, imageUrl, now, now
        );
    }

    public void update(
            String slug,
            String name,
            String region,
            String category,
            int durationDays,
            BigDecimal basePriceUsd,
            String summary,
            String description,
            String highlights,
            String imageUrl
    ) {
        this.slug = CatalogSlug.normalizeAndValidate(slug);
        this.name = CatalogSlug.normalizeRequiredText(name, "Name", 180);
        this.region = CatalogSlug.normalizeRequiredText(region, "Region", 100);
        this.category = CatalogSlug.normalizeRequiredText(category, "Category", 80);
        this.durationDays = validatePositiveInt(durationDays, "Duration days");
        this.basePriceUsd = normalizeNonNegativePrice(basePriceUsd, "Base price USD");
        this.summary = CatalogSlug.normalizeRequiredText(summary, "Summary", 500);
        this.description = CatalogSlug.normalizeRequiredText(description, "Description", 0);
        this.highlights = CatalogSlug.normalizeOptionalText(highlights, "Highlights", 0);
        this.imageUrl = CatalogSlug.normalizeOptionalText(imageUrl, "Image URL", 500);
        this.updatedAt = Instant.now();
    }

    private static int validatePositiveInt(int value, String fieldName) {
        if (value <= 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " must be greater than zero");
        }
        return value;
    }

    private static BigDecimal normalizeNonNegativePrice(BigDecimal value, String fieldName) {
        if (value == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " is required");
        }
        if (value.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " must not be negative");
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

    public int getDurationDays() {
        return durationDays;
    }

    public BigDecimal getBasePriceUsd() {
        return basePriceUsd;
    }

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }

    public String getHighlights() {
        return highlights;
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
