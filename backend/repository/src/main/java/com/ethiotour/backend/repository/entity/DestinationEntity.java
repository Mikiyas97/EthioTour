package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.Destination;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "destinations")
public class DestinationEntity extends BaseCatalogEntity {

    @Column(nullable = false, unique = true, length = 32)
    private String code;

    @Column(columnDefinition = "TEXT")
    private String categories;

    @Column(name = "cultural_note", columnDefinition = "TEXT")
    private String culturalNote;

    @Column(name = "safety_guideline", columnDefinition = "TEXT")
    private String safetyGuideline;

    @Column(name = "ticket_price_raw", length = 100)
    private String ticketPriceRaw;

    @Column(name = "entry_fee_etb", precision = 12, scale = 2)
    private BigDecimal entryFeeEtb;

    @Column(name = "opening_hours_raw", length = 120)
    private String openingHoursRaw;

    @Column(name = "opening_hours_display", length = 200)
    private String openingHoursDisplay;

    @Column(columnDefinition = "TEXT")
    private String highlights;

    @Column(name = "best_time_to_visit", length = 150)
    private String bestTimeToVisit;

    @Column(columnDefinition = "TEXT")
    private String gallery;

    @Column(nullable = false)
    private boolean unesco;

    @Column(nullable = false)
    private boolean featured;

    @Column(nullable = false)
    private boolean published = true;

    protected DestinationEntity() {
    }

    public String getCode() {
        return code;
    }

    public boolean isFeatured() {
        return featured;
    }

    public boolean isPublished() {
        return published;
    }

    public static DestinationEntity fromDomain(Destination destination) {
        DestinationEntity entity = new DestinationEntity();
        entity.id = destination.getId();
        entity.code = destination.getCode();
        entity.slug = destination.getSlug();
        entity.name = destination.getName();
        entity.region = destination.getRegion();
        entity.category = destination.getCategory();
        entity.categories = EntityCodec.joinPipe(destination.getCategories());
        entity.summary = destination.getSummary();
        entity.description = destination.getDescription();
        entity.culturalNote = destination.getCulturalNote();
        entity.safetyGuideline = destination.getSafetyGuideline();
        entity.ticketPriceRaw = destination.getTicketPriceRaw();
        entity.entryFeeEtb = destination.getEntryFeeEtb();
        entity.openingHoursRaw = destination.getOpeningHoursRaw();
        entity.openingHoursDisplay = destination.getOpeningHoursDisplay();
        entity.highlights = EntityCodec.joinComma(destination.getHighlights());
        entity.bestTimeToVisit = destination.getBestTimeToVisit();
        entity.imageUrl = destination.getImageUrl();
        entity.gallery = EntityCodec.joinPipe(destination.getGallery());
        entity.unesco = destination.isUnesco();
        entity.featured = destination.isFeatured();
        entity.published = destination.isPublished();
        entity.createdAt = destination.getCreatedAt();
        entity.updatedAt = destination.getUpdatedAt();
        return entity;
    }

    public Destination toDomain() {
        List<String> parsedCategories = EntityCodec.splitPipe(categories);
        if (parsedCategories.isEmpty() && category != null && !category.isBlank()) {
            parsedCategories = List.of(category);
        }
        List<String> parsedGallery = EntityCodec.splitPipe(gallery);
        return new Destination(
                id,
                code,
                slug,
                name,
                region,
                category,
                parsedCategories,
                summary,
                description,
                culturalNote,
                safetyGuideline,
                ticketPriceRaw,
                entryFeeEtb,
                openingHoursRaw,
                openingHoursDisplay,
                EntityCodec.splitComma(highlights),
                bestTimeToVisit,
                imageUrl,
                parsedGallery,
                unesco,
                featured,
                published,
                createdAt,
                updatedAt
        );
    }
}
