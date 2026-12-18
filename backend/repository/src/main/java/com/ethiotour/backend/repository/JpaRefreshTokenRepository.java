package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.RefreshTokenRepository;
import com.ethiotour.backend.domain.model.RefreshToken;
import com.ethiotour.backend.repository.entity.RefreshTokenEntity;
import com.ethiotour.backend.repository.jpa.RefreshTokenJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link RefreshTokenRepository}.
 */
@Repository
public class JpaRefreshTokenRepository implements RefreshTokenRepository {

    private final RefreshTokenJpaRepository refreshTokenJpaRepository;

    public JpaRefreshTokenRepository(RefreshTokenJpaRepository refreshTokenJpaRepository) {
        this.refreshTokenJpaRepository = refreshTokenJpaRepository;
    }

    @Override
    public Optional<RefreshToken> findByTokenHash(String tokenHash) {
        return refreshTokenJpaRepository.findByTokenHash(tokenHash).map(RefreshTokenEntity::toDomain);
    }

    @Override
    public RefreshToken save(RefreshToken token) {
        return refreshTokenJpaRepository.save(RefreshTokenEntity.fromDomain(token)).toDomain();
    }

    @Override
    public void revokeAllByUserId(UUID userId) {
        refreshTokenJpaRepository.revokeAllByUserId(userId);
    }
}
