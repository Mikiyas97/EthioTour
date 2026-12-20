package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.model.Favorite;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for visitor favorites.
 */
public interface FavoriteRepository {

    Favorite save(Favorite favorite);

    Optional<Favorite> findById(UUID id);

    Optional<Favorite> findByIdAndVisitorId(UUID id, UUID visitorId);

    Optional<Favorite> findByVisitorIdAndContentTypeAndContentId(
            UUID visitorId,
            ContentType contentType,
            UUID contentId
    );

    Page<Favorite> findByVisitorId(UUID visitorId, Pageable pageable);

    Page<Favorite> findByVisitorIdAndContentType(UUID visitorId, ContentType contentType, Pageable pageable);

    boolean existsByVisitorIdAndContentTypeAndContentId(UUID visitorId, ContentType contentType, UUID contentId);

    void deleteById(UUID id);
}
