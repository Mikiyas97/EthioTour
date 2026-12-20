package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.model.Review;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "reviews")
public class ReviewEntity {

    @Id
    @Column(name = "id", nullable = false, updatable = false, length = 36)
    private UUID id;

    @Column(name = "user_id", nullable = false, length = 36)
    private UUID userId;

    @Column(name = "author_name", nullable = false, length = 150)
    private String authorName;

    @Enumerated(EnumType.STRING)
    @Column(name = "content_type", nullable = false, length = 32)
    private ContentType contentType;

    @Column(name = "content_id", nullable = false, length = 36)
    private UUID contentId;

    @Column(name = "rating", nullable = false)
    private int rating;

    @Column(name = "comment", nullable = false, columnDefinition = "TEXT")
    private String comment;

    @Column(name = "published", nullable = false)
    private boolean published;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected ReviewEntity() {
    }

    public static ReviewEntity fromDomain(Review review) {
        ReviewEntity e = new ReviewEntity();
        e.id = review.getId();
        e.userId = review.getUserId();
        e.authorName = review.getAuthorName();
        e.contentType = review.getContentType();
        e.contentId = review.getContentId();
        e.rating = review.getRating();
        e.comment = review.getComment();
        e.published = review.isPublished();
        e.createdAt = review.getCreatedAt();
        e.updatedAt = review.getUpdatedAt();
        return e;
    }

    public Review toDomain() {
        return new Review(id, userId, authorName, contentType, contentId, rating, comment, published, createdAt, updatedAt);
    }
}
