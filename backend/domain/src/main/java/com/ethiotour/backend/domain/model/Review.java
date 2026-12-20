package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;

import java.time.Instant;
import java.util.UUID;

/**
 * Framework-agnostic domain model representing a traveler review on a catalog item.
 */
public class Review {

    private final UUID id;
    private final UUID userId;
    private String authorName;
    private final ContentType contentType;
    private final UUID contentId;
    private int rating;
    private String comment;
    private boolean published;
    private final Instant createdAt;
    private Instant updatedAt;

    public Review(
            UUID id,
            UUID userId,
            String authorName,
            ContentType contentType,
            UUID contentId,
            int rating,
            String comment,
            boolean published,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id != null ? id : UUID.randomUUID();
        if (userId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "User ID is required");
        }
        if (contentType == null || contentId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Content type and ID are required");
        }
        this.userId = userId;
        this.authorName = normalizeText(authorName, "Author name", 150);
        this.contentType = contentType;
        this.contentId = contentId;
        this.rating = validateRating(rating);
        this.comment = normalizeText(comment, "Comment", 2000);
        this.published = published;
        Instant now = Instant.now();
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static Review create(
            UUID userId,
            String authorName,
            ContentType contentType,
            UUID contentId,
            int rating,
            String comment
    ) {
        Instant now = Instant.now();
        return new Review(UUID.randomUUID(), userId, authorName, contentType, contentId, rating, comment, true, now, now);
    }

    public void update(String authorName, int rating, String comment) {
        this.authorName = normalizeText(authorName, "Author name", 150);
        this.rating = validateRating(rating);
        this.comment = normalizeText(comment, "Comment", 2000);
        this.updatedAt = Instant.now();
    }

    public void setPublished(boolean published) {
        this.published = published;
        this.updatedAt = Instant.now();
    }

    private static int validateRating(int rating) {
        if (rating < 1 || rating > 5) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Rating must be between 1 and 5");
        }
        return rating;
    }

    private static String normalizeText(String value, String label, int maxLen) {
        if (value == null || value.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, label + " must not be blank");
        }
        String trimmed = value.trim();
        if (trimmed.length() > maxLen) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, label + " must not exceed " + maxLen + " characters");
        }
        return trimmed;
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public ContentType getContentType() {
        return contentType;
    }

    public UUID getContentId() {
        return contentId;
    }

    public int getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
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
