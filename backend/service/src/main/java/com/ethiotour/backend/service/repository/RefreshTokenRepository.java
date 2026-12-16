package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.RefreshToken;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for hashed refresh tokens.
 */
public interface RefreshTokenRepository {

    Optional<RefreshToken> findByTokenHash(String tokenHash);

    RefreshToken save(RefreshToken token);

    void revokeAllByUserId(UUID userId);
}
