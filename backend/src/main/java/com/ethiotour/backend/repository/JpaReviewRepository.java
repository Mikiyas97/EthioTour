package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.ModerationStatus;
import com.ethiotour.backend.domain.model.Review;
import com.ethiotour.backend.domain.valueobject.ReviewStats;
import com.ethiotour.backend.repository.entity.ReviewEntity;
import com.ethiotour.backend.repository.jpa.ReviewJpaRepository;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link ReviewRepository}.
 */
@Repository
public class JpaReviewRepository implements ReviewRepository {

    private final ReviewJpaRepository reviewJpaRepository;

    public JpaReviewRepository(ReviewJpaRepository reviewJpaRepository) {
        this.reviewJpaRepository = reviewJpaRepository;
    }

    @Override
    public Optional<Review> findById(UUID id) {
        return reviewJpaRepository.findById(id).map(ReviewEntity::toDomain);
    }

    @Override
    public Optional<Review> findByVisitorIdAndContentTypeAndContentId(
            UUID visitorId,
            ContentType contentType,
            UUID contentId
    ) {
        return reviewJpaRepository
                .findByVisitorIdAndContentTypeAndContentId(visitorId, contentType, contentId)
                .map(ReviewEntity::toDomain);
    }

    @Override
    public boolean existsByVisitorIdAndContentTypeAndContentId(
            UUID visitorId,
            ContentType contentType,
            UUID contentId
    ) {
        return reviewJpaRepository.existsByVisitorIdAndContentTypeAndContentId(visitorId, contentType, contentId);
    }

    @Override
    public List<Review> findByVisitorId(UUID visitorId) {
        return reviewJpaRepository.findByVisitorId(visitorId).stream()
                .map(ReviewEntity::toDomain)
                .toList();
    }

    @Override
    public Page<Review> findApproved(ContentType contentType, UUID contentId, Pageable pageable) {
        Specification<ReviewEntity> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.equal(root.get("moderationStatus"), ModerationStatus.APPROVED));
            if (contentType != null) {
                predicates.add(cb.equal(root.get("contentType"), contentType));
            }
            if (contentId != null) {
                predicates.add(cb.equal(root.get("contentId"), contentId));
            }
            return cb.and(predicates.toArray(Predicate[]::new));
        };
        return reviewJpaRepository.findAll(spec, pageable).map(ReviewEntity::toDomain);
    }

    @Override
    public Page<Review> findAllForAdmin(ModerationStatus moderationStatus, Pageable pageable) {
        if (moderationStatus == null) {
            return reviewJpaRepository.findAll(pageable).map(ReviewEntity::toDomain);
        }
        return reviewJpaRepository.findByModerationStatus(moderationStatus, pageable).map(ReviewEntity::toDomain);
    }

    @Override
    public ReviewStats calculateApprovedStats(ContentType contentType, UUID contentId) {
        List<Object[]> rows;
        if (contentType != null && contentId != null) {
            rows = reviewJpaRepository.countByRatingAndStatusAndContentTypeAndContentId(
                    ModerationStatus.APPROVED, contentType, contentId);
        } else if (contentType != null) {
            rows = reviewJpaRepository.countByRatingAndStatusAndContentType(
                    ModerationStatus.APPROVED, contentType);
        } else if (contentId != null) {
            rows = reviewJpaRepository.countByRatingAndStatusAndContentId(
                    ModerationStatus.APPROVED, contentId);
        } else {
            rows = reviewJpaRepository.countByRatingAndStatus(ModerationStatus.APPROVED);
        }

        Map<Integer, Long> counts = new LinkedHashMap<>();
        for (Object[] row : rows) {
            Integer rating = (Integer) row[0];
            Long count = ((Number) row[1]).longValue();
            counts.put(rating, count);
        }
        return ReviewStats.fromRatingCounts(counts);
    }

    @Override
    public Review save(Review review) {
        return reviewJpaRepository.save(ReviewEntity.fromDomain(review)).toDomain();
    }

    @Override
    public void deleteById(UUID id) {
        reviewJpaRepository.deleteById(id);
    }
}
