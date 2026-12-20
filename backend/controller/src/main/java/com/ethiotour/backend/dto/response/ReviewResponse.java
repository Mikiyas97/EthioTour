package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.model.Review;

import java.time.Instant;
import java.util.UUID;

public record ReviewResponse(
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

    public static ReviewResponse fromDomain(Review review) {
        return new ReviewResponse(
                review.getId(),
                review.getUserId(),
                review.getAuthorName(),
                review.getContentType(),
                review.getContentId(),
                review.getRating(),
                review.getComment(),
                review.isPublished(),
                review.getCreatedAt(),
                review.getUpdatedAt()
        );
    }
}
