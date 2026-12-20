package com.ethiotour.backend.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Framework-agnostic Ethiopian tourism destination domain model.
 */
public class Destination {

    private final UUID id;
    private final String code;
    private final String slug;
    private final String name;
    private final String region;
    private final String category;
    private final List<String> categories;
    private final String summary;
    private final String description;
    private final String culturalNote;
    private final String safetyGuideline;
    private final String ticketPriceRaw;
    private final BigDecimal entryFeeEtb;
    private final String openingHoursRaw;
    private final String openingHoursDisplay;
    private final List<String> highlights;
    private final String bestTimeToVisit;
    private final String imageUrl;
    private final List<String> gallery;
    private final boolean unesco;
    private final boolean featured;
    private final boolean published;
    private final Instant createdAt;
    private final Instant updatedAt;

    public Destination(
            UUID id,
            String code,
            String slug,
            String name,
            String region,
            String category,
            String summary,
            String description,
            List<String> highlights,
            String bestTimeToVisit,
            String imageUrl,
            boolean featured,
            Instant createdAt,
            Instant updatedAt
    ) {
        this(
                id, code, slug, name, region, category,
                category != null && !category.isBlank() ? List.of(category) : List.of(),
                summary, description, null, null, null, null, null, null,
                highlights, bestTimeToVisit, imageUrl,
                imageUrl != null && !imageUrl.isBlank() ? List.of(imageUrl) : List.of(),
                false, featured, true, createdAt, updatedAt
        );
    }

    public Destination(
            UUID id,
            String code,
            String slug,
            String name,
            String region,
            String category,
            List<String> categories,
            String summary,
            String description,
            String culturalNote,
            String safetyGuideline,
            String ticketPriceRaw,
            BigDecimal entryFeeEtb,
            String openingHoursRaw,
            String openingHoursDisplay,
            List<String> highlights,
            String bestTimeToVisit,
            String imageUrl,
            List<String> gallery,
            boolean unesco,
            boolean featured,
            boolean published,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id;
        this.code = code;
        this.slug = slug;
        this.name = name;
        this.region = region;
        this.category = category;
        this.categories = (categories == null || categories.isEmpty())
                ? (category != null && !category.isBlank() ? List.of(category) : List.of())
                : List.copyOf(categories);
        this.summary = summary;
        this.description = description;
        this.culturalNote = culturalNote;
        this.safetyGuideline = safetyGuideline;
        this.ticketPriceRaw = ticketPriceRaw;
        this.entryFeeEtb = entryFeeEtb;
        this.openingHoursRaw = openingHoursRaw;
        this.openingHoursDisplay = openingHoursDisplay;
        this.highlights = highlights == null ? List.of() : List.copyOf(highlights);
        this.bestTimeToVisit = bestTimeToVisit;
        this.imageUrl = imageUrl;
        this.gallery = (gallery == null || gallery.isEmpty())
                ? (imageUrl != null && !imageUrl.isBlank() ? List.of(imageUrl) : List.of())
                : List.copyOf(gallery);
        this.unesco = unesco;
        this.featured = featured;
        this.published = published;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public String getCode() {
        return code;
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

    public List<String> getCategories() {
        return categories;
    }

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }

    public String getCulturalNote() {
        return culturalNote;
    }

    public String getSafetyGuideline() {
        return safetyGuideline;
    }

    public String getTicketPriceRaw() {
        return ticketPriceRaw;
    }

    public BigDecimal getEntryFeeEtb() {
        return entryFeeEtb;
    }

    public String getOpeningHoursRaw() {
        return openingHoursRaw;
    }

    public String getOpeningHoursDisplay() {
        return openingHoursDisplay;
    }

    public List<String> getHighlights() {
        return highlights;
    }

    public String getBestTimeToVisit() {
        return bestTimeToVisit;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public List<String> getGallery() {
        return gallery;
    }

    public boolean isUnesco() {
        return unesco;
    }

    public boolean isFeatured() {
        return featured;
    }

    public boolean isPublished() {
        return published;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
