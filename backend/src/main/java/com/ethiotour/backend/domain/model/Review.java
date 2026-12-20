package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.ModerationStatus;
import com.ethiotour.backend.domain.exception.DomainException;

import java.time.Instant;
import java.util.UUID;

/**
 * Framework-independent domain model representing a visitor review of a catalog item.
 */
public class Review {

    public static final int MIN_RATING = 1;
    public static final int MAX_RATING = 5;
    public static final int MAX_TITLE_LENGTH = 150;
    public static final int MAX_COMMENT_LENGTH = 2000;

    private final UUID id;
    private final UUID visitorId;
    private final ContentType contentType;
    private final UUID contentId;
    private int rating;
    private String title;
    private String comment;
    private ModerationStatus moderationStatus;
    private UUID moderatedBy;
    private Instant moderatedAt;
    private final Instant createdAt;
    private Instant updatedAt;

    public Review(
            UUID id,
            UUID visitorId,
            ContentType contentType,
            UUID contentId,
            int rating,
            String title,
            String comment,
            ModerationStatus moderationStatus,
            UUID moderatedBy,
            Instant moderatedAt,
            Instant createdAt,
            Instant updatedAt
    ) {
        Instant now = Instant.now();
        this.id = id != null ? id : UUID.randomUUID();
        if (visitorId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Visitor ID must not be null");
        }
        if (contentType == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Content type must not be null");
        }
        if (contentId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Content ID must not be null");
        }
        this.visitorId = visitorId;
        this.contentType = contentType;
        this.contentId = contentId;
        this.rating = validateRating(rating);
        this.title = normalizeOptionalText(title, "Title", MAX_TITLE_LENGTH);
        this.comment = normalizeOptionalText(comment, "Comment", MAX_COMMENT_LENGTH);
        this.moderationStatus = moderationStatus != null ? moderationStatus : ModerationStatus.PENDING;
        this.moderatedBy = moderatedBy;
        this.moderatedAt = moderatedAt;
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static Review createPending(
            UUID visitorId,
            ContentType contentType,
            UUID contentId,
            int rating,
            String title,
            String comment
    ) {
        Instant now = Instant.now();
        return new Review(
                UUID.randomUUID(),
                visitorId,
                contentType,
                contentId,
                rating,
                title,
                comment,
                ModerationStatus.PENDING,
                null,
                null,
                now,
                now
        );
    }

    /**
     * Records an administrator moderation decision ({@code APPROVED} or {@code REJECTED}).
     */
    public void moderate(UUID moderatorId, ModerationStatus decision) {
        if (moderatorId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Moderator ID must not be null");
        }
        if (decision != ModerationStatus.APPROVED && decision != ModerationStatus.REJECTED) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Moderation status must be APPROVED or REJECTED"
            );
        }
        Instant now = Instant.now();
        this.moderationStatus = decision;
        this.moderatedBy = moderatorId;
        this.moderatedAt = now;
        this.updatedAt = now;
    }

    public void updateContent(int rating, String title, String comment) {
        this.rating = validateRating(rating);
        this.title = normalizeOptionalText(title, "Title", MAX_TITLE_LENGTH);
        this.comment = normalizeOptionalText(comment, "Comment", MAX_COMMENT_LENGTH);
        this.updatedAt = Instant.now();
    }

    private static int validateRating(int rating) {
        if (rating < MIN_RATING || rating > MAX_RATING) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Rating must be between " + MIN_RATING + " and " + MAX_RATING
            );
        }
        return rating;
    }

    private static String normalizeOptionalText(String value, String fieldName, int maxLength) {
        if (value == null || value.isBlank()) {
            return null;
        }
        String trimmed = value.trim();
        if (trimmed.length() > maxLength) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    fieldName + " must not exceed " + maxLength + " characters"
            );
        }
        return trimmed;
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

    public int getRating() {
        return rating;
    }

    public String getTitle() {
        return title;
    }

    public String getComment() {
        return comment;
    }

    public ModerationStatus getModerationStatus() {
        return moderationStatus;
    }

    public UUID getModeratedBy() {
        return moderatedBy;
    }

    public Instant getModeratedAt() {
        return moderatedAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
