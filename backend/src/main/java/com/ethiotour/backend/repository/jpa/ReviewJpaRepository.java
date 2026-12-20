package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.ModerationStatus;
import com.ethiotour.backend.repository.entity.ReviewEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReviewJpaRepository extends JpaRepository<ReviewEntity, UUID>, JpaSpecificationExecutor<ReviewEntity> {

    Optional<ReviewEntity> findByVisitorIdAndContentTypeAndContentId(
            UUID visitorId,
            ContentType contentType,
            UUID contentId
    );

    boolean existsByVisitorIdAndContentTypeAndContentId(
            UUID visitorId,
            ContentType contentType,
            UUID contentId
    );

    List<ReviewEntity> findByVisitorId(UUID visitorId);

    Page<ReviewEntity> findByModerationStatus(ModerationStatus moderationStatus, Pageable pageable);

    @Query("SELECT r.rating, COUNT(r) FROM ReviewEntity r WHERE r.moderationStatus = :status GROUP BY r.rating")
    List<Object[]> countByRatingAndStatus(@Param("status") ModerationStatus status);

    @Query("SELECT r.rating, COUNT(r) FROM ReviewEntity r WHERE r.moderationStatus = :status "
            + "AND r.contentType = :contentType GROUP BY r.rating")
    List<Object[]> countByRatingAndStatusAndContentType(
            @Param("status") ModerationStatus status,
            @Param("contentType") ContentType contentType
    );

    @Query("SELECT r.rating, COUNT(r) FROM ReviewEntity r WHERE r.moderationStatus = :status "
            + "AND r.contentId = :contentId GROUP BY r.rating")
    List<Object[]> countByRatingAndStatusAndContentId(
            @Param("status") ModerationStatus status,
            @Param("contentId") UUID contentId
    );

    @Query("SELECT r.rating, COUNT(r) FROM ReviewEntity r WHERE r.moderationStatus = :status "
            + "AND r.contentType = :contentType AND r.contentId = :contentId GROUP BY r.rating")
    List<Object[]> countByRatingAndStatusAndContentTypeAndContentId(
            @Param("status") ModerationStatus status,
            @Param("contentType") ContentType contentType,
            @Param("contentId") UUID contentId
    );
}
