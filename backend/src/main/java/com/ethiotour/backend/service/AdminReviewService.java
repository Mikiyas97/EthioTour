package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.ModerationStatus;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Review;
import com.ethiotour.backend.repository.ReviewRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Administrator operations for listing and moderating visitor reviews.
 */
@Service
public class AdminReviewService {

    public static final int DEFAULT_PAGE_SIZE = 20;
    public static final int MAX_PAGE_SIZE = 100;

    private final ReviewRepository reviewRepository;

    public AdminReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @Transactional(readOnly = true)
    public Page<Review> listReviews(ModerationStatus moderationStatus, int page, int size) {
        if (page < 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Page index must not be negative");
        }
        if (size < 1 || size > MAX_PAGE_SIZE) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Page size must be between 1 and " + MAX_PAGE_SIZE
            );
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return reviewRepository.findAllForAdmin(moderationStatus, pageable);
    }

    @Transactional
    public Review moderateReview(UUID reviewId, UUID moderatorId, ModerationStatus decision) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new DomainException(
                        DomainErrorCode.NOT_FOUND,
                        "Review not found: " + reviewId
                ));
        review.moderate(moderatorId, decision);
        return reviewRepository.save(review);
    }
}
