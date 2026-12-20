package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.model.Review;

import java.time.Instant;
import java.util.UUID;

/**
 * Publicly exposed review DTO omitting internal moderation and personal fields.
 */
public record PublicReviewResponse(
        UUID id,
        ContentType contentType,
        UUID contentId,
        int rating,
        String title,
        String comment,
        Instant createdAt,
        Instant updatedAt
) {

    public static PublicReviewResponse fromDomain(Review review) {
        return new PublicReviewResponse(
                review.getId(),
                review.getContentType(),
                review.getContentId(),
                review.getRating(),
                review.getTitle(),
                review.getComment(),
                review.getCreatedAt(),
                review.getUpdatedAt()
        );
    }
}
