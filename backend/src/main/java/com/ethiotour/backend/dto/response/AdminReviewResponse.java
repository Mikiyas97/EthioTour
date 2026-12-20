package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.ModerationStatus;
import com.ethiotour.backend.domain.model.Review;

import java.time.Instant;
import java.util.UUID;

/**
 * Administrator-facing review DTO including moderation metadata.
 */
public record AdminReviewResponse(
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

    public static AdminReviewResponse fromDomain(Review review) {
        return new AdminReviewResponse(
                review.getId(),
                review.getVisitorId(),
                review.getContentType(),
                review.getContentId(),
                review.getRating(),
                review.getTitle(),
                review.getComment(),
                review.getModerationStatus(),
                review.getModeratedBy(),
                review.getModeratedAt(),
                review.getCreatedAt(),
                review.getUpdatedAt()
        );
    }
}
