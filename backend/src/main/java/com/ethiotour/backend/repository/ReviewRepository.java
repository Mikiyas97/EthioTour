package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.model.Review;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for visitor reviews.
 */
public interface ReviewRepository {

    Optional<Review> findById(UUID id);

    Optional<Review> findByVisitorIdAndContentTypeAndContentId(
            UUID visitorId,
            ContentType contentType,
            UUID contentId
    );

    boolean existsByVisitorIdAndContentTypeAndContentId(
            UUID visitorId,
            ContentType contentType,
            UUID contentId
    );

    List<Review> findByVisitorId(UUID visitorId);

    Review save(Review review);

    void deleteById(UUID id);
}
