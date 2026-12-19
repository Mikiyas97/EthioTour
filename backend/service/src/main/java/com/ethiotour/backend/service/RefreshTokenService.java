package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.RefreshToken;
import com.ethiotour.backend.service.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;
import java.util.UUID;

/**
 * Manages opaque refresh-token issuance, SHA-256 hashing, rotation, and revocation.
 */
@Service
public class RefreshTokenService {

    private static final int TOKEN_BYTES = 48;

    private final RefreshTokenRepository refreshTokenRepository;
    private final long refreshTokenExpirationMs;
    private final SecureRandom secureRandom = new SecureRandom();

    public RefreshTokenService(
            RefreshTokenRepository refreshTokenRepository,
            @Value("${app.jwt.refresh-token-expiration-ms:604800000}") long refreshTokenExpirationMs
    ) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.refreshTokenExpirationMs = refreshTokenExpirationMs;
    }

    @Transactional
    public String issueRefreshToken(UUID userId) {
        String rawToken = generateOpaqueToken();
        String hash = hashToken(rawToken);
        Instant expiresAt = Instant.now().plusMillis(refreshTokenExpirationMs);
        refreshTokenRepository.save(RefreshToken.issue(userId, hash, expiresAt));
        return rawToken;
    }

    @Transactional
    public RefreshToken consumeValidToken(String rawToken) {
        String hash = hashToken(rawToken);
        RefreshToken token = refreshTokenRepository.findByTokenHash(hash)
                .orElseThrow(() -> new DomainException(DomainErrorCode.UNAUTHORIZED, "Invalid or expired refresh token"));
        if (!token.isUsable(Instant.now())) {
            throw new DomainException(DomainErrorCode.UNAUTHORIZED, "Invalid or expired refresh token");
        }
        token.revoke();
        return refreshTokenRepository.save(token);
    }

    @Transactional
    public void revokeToken(String rawToken) {
        if (rawToken == null || rawToken.isBlank()) {
            return;
        }
        refreshTokenRepository.findByTokenHash(hashToken(rawToken)).ifPresent(token -> {
            if (!token.isRevoked()) {
                token.revoke();
                refreshTokenRepository.save(token);
            }
        });
    }

    @Transactional
    public void revokeAllForUser(UUID userId) {
        refreshTokenRepository.revokeAllByUserId(userId);
    }

    private String generateOpaqueToken() {
        byte[] bytes = new byte[TOKEN_BYTES];
        secureRandom.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    static String hashToken(String rawToken) {
        if (rawToken == null || rawToken.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Refresh token must not be blank");
        }
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashed = digest.digest(rawToken.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hashed);
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException("SHA-256 algorithm unavailable", ex);
        }
    }
}
