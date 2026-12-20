package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.ModerationStatus;
import com.ethiotour.backend.domain.model.Review;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.time.Instant;
import java.util.UUID;

/**
 * JPA entity mapping the {@code reviews} table.
 */
@Entity
@Table(
        name = "reviews",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_reviews_visitor_content",
                columnNames = {"visitor_id", "content_type", "content_id"}
        )
)
public class ReviewEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "visitor_id", nullable = false, updatable = false)
    private UUID visitorId;

    @Enumerated(EnumType.STRING)
    @Column(name = "content_type", nullable = false, length = 40, updatable = false)
    private ContentType contentType;

    @Column(name = "content_id", nullable = false, updatable = false)
    private UUID contentId;

    @Column(nullable = false)
    private int rating;

    @Column(length = 150)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String comment;

    @Enumerated(EnumType.STRING)
    @Column(name = "moderation_status", nullable = false, length = 20)
    private ModerationStatus moderationStatus;

    @Column(name = "moderated_by")
    private UUID moderatedBy;

    @Column(name = "moderated_at")
    private Instant moderatedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected ReviewEntity() {
    }

    public static ReviewEntity fromDomain(Review review) {
        ReviewEntity entity = new ReviewEntity();
        entity.id = review.getId();
        entity.visitorId = review.getVisitorId();
        entity.contentType = review.getContentType();
        entity.contentId = review.getContentId();
        entity.rating = review.getRating();
        entity.title = review.getTitle();
        entity.comment = review.getComment();
        entity.moderationStatus = review.getModerationStatus();
        entity.moderatedBy = review.getModeratedBy();
        entity.moderatedAt = review.getModeratedAt();
        entity.createdAt = review.getCreatedAt();
        entity.updatedAt = review.getUpdatedAt();
        return entity;
    }

    public Review toDomain() {
        return new Review(
                id,
                visitorId,
                contentType,
                contentId,
                rating,
                title,
                comment,
                moderationStatus,
                moderatedBy,
                moderatedAt,
                createdAt,
                updatedAt
        );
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
