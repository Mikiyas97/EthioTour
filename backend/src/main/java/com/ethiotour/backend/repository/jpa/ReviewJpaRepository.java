package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.repository.entity.ReviewEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReviewJpaRepository extends JpaRepository<ReviewEntity, UUID> {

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
}
