package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.repository.entity.FavoriteEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FavoriteJpaRepository extends JpaRepository<FavoriteEntity, UUID> {

    Page<FavoriteEntity> findByVisitorId(UUID visitorId, Pageable pageable);

    Optional<FavoriteEntity> findByIdAndVisitorId(UUID id, UUID visitorId);

    boolean existsByVisitorIdAndContentTypeAndContentId(UUID visitorId, ContentType contentType, UUID contentId);
}
