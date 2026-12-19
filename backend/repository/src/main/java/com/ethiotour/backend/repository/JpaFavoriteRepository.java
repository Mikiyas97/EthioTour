package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.FavoriteRepository;
import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.model.Favorite;
import com.ethiotour.backend.repository.entity.FavoriteEntity;
import com.ethiotour.backend.repository.jpa.FavoriteJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link FavoriteRepository}.
 */
@Repository
public class JpaFavoriteRepository implements FavoriteRepository {

    private final FavoriteJpaRepository favoriteJpaRepository;

    public JpaFavoriteRepository(FavoriteJpaRepository favoriteJpaRepository) {
        this.favoriteJpaRepository = favoriteJpaRepository;
    }

    @Override
    public Favorite save(Favorite favorite) {
        return favoriteJpaRepository.save(FavoriteEntity.fromDomain(favorite)).toDomain();
    }

    @Override
    public Optional<Favorite> findById(UUID id) {
        return favoriteJpaRepository.findById(id).map(FavoriteEntity::toDomain);
    }

    @Override
    public Optional<Favorite> findByIdAndVisitorId(UUID id, UUID visitorId) {
        return favoriteJpaRepository.findByIdAndVisitorId(id, visitorId).map(FavoriteEntity::toDomain);
    }

    @Override
    public Optional<Favorite> findByVisitorIdAndContentTypeAndContentId(
            UUID visitorId,
            ContentType contentType,
            UUID contentId
    ) {
        return favoriteJpaRepository.findByVisitorIdAndContentTypeAndContentId(visitorId, contentType, contentId)
                .map(FavoriteEntity::toDomain);
    }

    @Override
    public Page<Favorite> findByVisitorId(UUID visitorId, Pageable pageable) {
        return favoriteJpaRepository.findByVisitorId(visitorId, pageable).map(FavoriteEntity::toDomain);
    }

    @Override
    public Page<Favorite> findByVisitorIdAndContentType(UUID visitorId, ContentType contentType, Pageable pageable) {
        return favoriteJpaRepository.findByVisitorIdAndContentType(visitorId, contentType, pageable)
                .map(FavoriteEntity::toDomain);
    }

    @Override
    public boolean existsByVisitorIdAndContentTypeAndContentId(UUID visitorId, ContentType contentType, UUID contentId) {
        return favoriteJpaRepository.existsByVisitorIdAndContentTypeAndContentId(visitorId, contentType, contentId);
    }

    @Override
    public void deleteById(UUID id) {
        favoriteJpaRepository.deleteById(id);
    }
}
