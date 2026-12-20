package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.model.Review;
import com.ethiotour.backend.repository.entity.ReviewEntity;
import com.ethiotour.backend.repository.jpa.ReviewJpaRepository;
import com.ethiotour.backend.service.repository.ReviewRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaReviewRepository implements ReviewRepository {

    private final ReviewJpaRepository reviewJpaRepository;

    public JpaReviewRepository(ReviewJpaRepository reviewJpaRepository) {
        this.reviewJpaRepository = reviewJpaRepository;
    }

    @Override
    public Review save(Review review) {
        return reviewJpaRepository.save(ReviewEntity.fromDomain(review)).toDomain();
    }

    @Override
    public Optional<Review> findById(UUID id) {
        return reviewJpaRepository.findById(id).map(ReviewEntity::toDomain);
    }

    @Override
    public Optional<Review> findByUserAndItem(UUID userId, ContentType contentType, UUID contentId) {
        return reviewJpaRepository.findByUserIdAndContentTypeAndContentId(userId, contentType, contentId)
                .map(ReviewEntity::toDomain);
    }

    @Override
    public List<Review> findPublishedByItem(ContentType contentType, UUID contentId) {
        return reviewJpaRepository
                .findByContentTypeAndContentIdAndPublishedTrueOrderByCreatedAtDesc(contentType, contentId)
                .stream()
                .map(ReviewEntity::toDomain)
                .toList();
    }

    @Override
    public Page<Review> findAll(Pageable pageable) {
        return reviewJpaRepository.findAll(pageable).map(ReviewEntity::toDomain);
    }

    @Override
    public void deleteById(UUID id) {
        reviewJpaRepository.deleteById(id);
    }
}
