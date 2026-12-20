package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Review;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.service.repository.FavoriteCatalogRepository;
import com.ethiotour.backend.service.repository.ReviewRepository;
import com.ethiotour.backend.service.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * Coordinates traveler reviews and ratings across tourism catalog items.
 */
@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final FavoriteCatalogRepository catalogRepository;

    public ReviewService(
            ReviewRepository reviewRepository,
            UserRepository userRepository,
            FavoriteCatalogRepository catalogRepository
    ) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.catalogRepository = catalogRepository;
    }

    @Transactional
    public Review submitReview(UUID userId, ContentType contentType, UUID contentId, int rating, String comment) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.UNAUTHORIZED, "Authenticated user not found"));
        if (!user.isActive()) {
            throw new DomainException(DomainErrorCode.FORBIDDEN, "Account is deactivated");
        }
        catalogRepository.findSummary(contentType, contentId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Catalog item not found: " + contentId));

        if (reviewRepository.findByUserAndItem(userId, contentType, contentId).isPresent()) {
            throw new DomainException(
                    DomainErrorCode.CONFLICT,
                    "You have already submitted a review for this item"
            );
        }

        Review review = Review.create(userId, user.getFullName(), contentType, contentId, rating, comment);
        return reviewRepository.save(review);
    }

    @Transactional(readOnly = true)
    public ItemReviewsView listForItem(ContentType contentType, UUID contentId) {
        List<Review> reviews = reviewRepository.findPublishedByItem(contentType, contentId);
        double avg = reviews.stream().mapToInt(Review::getRating).average().orElse(0.0);
        return new ItemReviewsView(Math.round(avg * 10.0) / 10.0, reviews.size(), reviews);
    }

    @Transactional(readOnly = true)
    public Page<Review> listAll(int page, int size) {
        int safePage = Math.max(0, page);
        int safeSize = Math.min(100, Math.max(1, size));
        return reviewRepository.findAll(PageRequest.of(safePage, safeSize, Sort.by(Sort.Order.desc("createdAt"))));
    }

    @Transactional
    public Review updatePublishStatus(UUID reviewId, boolean published) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Review not found: " + reviewId));
        review.setPublished(published);
        return reviewRepository.save(review);
    }

    @Transactional
    public void deleteReview(UUID actorId, boolean isAdmin, UUID reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Review not found: " + reviewId));
        if (!isAdmin && !review.getUserId().equals(actorId)) {
            throw new DomainException(DomainErrorCode.FORBIDDEN, "You can only delete your own review");
        }
        reviewRepository.deleteById(reviewId);
    }

    public record ItemReviewsView(double averageRating, long reviewCount, List<Review> reviews) {
    }
}
