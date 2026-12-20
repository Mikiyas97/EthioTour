package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.model.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for traveler reviews and ratings.
 */
public interface ReviewRepository {

    Review save(Review review);

    Optional<Review> findById(UUID id);

    Optional<Review> findByUserAndItem(UUID userId, ContentType contentType, UUID contentId);

    List<Review> findPublishedByItem(ContentType contentType, UUID contentId);

    Page<Review> findAll(Pageable pageable);

    void deleteById(UUID id);
}
