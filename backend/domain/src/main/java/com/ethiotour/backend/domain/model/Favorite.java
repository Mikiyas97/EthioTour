package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;

import java.time.Instant;
import java.util.UUID;

/**
 * Framework-agnostic domain model representing a visitor's saved destination or experience.
 */
public class Favorite {

    private final UUID id;
    private final UUID visitorId;
    private final ContentType contentType;
    private final UUID contentId;
    private final String metadataSnapshot;
    private final String notes;
    private final Instant createdAt;

    public Favorite(
            UUID id,
            UUID visitorId,
            ContentType contentType,
            UUID contentId,
            String metadataSnapshot,
            String notes,
            Instant createdAt
    ) {
        this.id = id != null ? id : UUID.randomUUID();
        if (visitorId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Visitor ID must not be null");
        }
        if (contentType != ContentType.DESTINATION
                && contentType != ContentType.EXPERIENCE
                && contentType != ContentType.TOUR_PACKAGE
                && contentType != ContentType.ACCOMMODATION) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Favorites only support DESTINATION, EXPERIENCE, TOUR_PACKAGE, or ACCOMMODATION content types"
            );
        }
        if (contentId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Content ID must not be null");
        }
        this.visitorId = visitorId;
        this.contentType = contentType;
        this.contentId = contentId;
        this.metadataSnapshot = normalizeOptional(metadataSnapshot);
        this.notes = normalizeOptional(notes);
        this.createdAt = createdAt != null ? createdAt : Instant.now();
    }

    public static Favorite create(
            UUID visitorId,
            ContentType contentType,
            UUID contentId,
            String metadataSnapshot,
            String notes
    ) {
        return new Favorite(
                UUID.randomUUID(),
                visitorId,
                contentType,
                contentId,
                metadataSnapshot,
                notes,
                Instant.now()
        );
    }

    private static String normalizeOptional(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    public UUID getId() {
        return id;
    }

    public UUID getVisitorId() {
        return visitorId;
    }

    public ContentType getContentType() {
        return contentType;
    }

    public UUID getContentId() {
        return contentId;
    }

    public String getMetadataSnapshot() {
        return metadataSnapshot;
    }

    public String getNotes() {
        return notes;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
