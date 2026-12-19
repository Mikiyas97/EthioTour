package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;

import java.time.Instant;
import java.util.UUID;

/**
 * Persisted refresh-token domain entity storing only the SHA-256 hash of the opaque token.
 */
public class RefreshToken {

    private final UUID id;
    private final UUID userId;
    private final String tokenHash;
    private final Instant expiresAt;
    private boolean revoked;
    private final Instant createdAt;

    public RefreshToken(
            UUID id,
            UUID userId,
            String tokenHash,
            Instant expiresAt,
            boolean revoked,
            Instant createdAt
    ) {
        this.id = id != null ? id : UUID.randomUUID();
        if (userId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "User ID must not be null");
        }
        if (tokenHash == null || tokenHash.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Token hash must not be blank");
        }
        if (expiresAt == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Expiry timestamp must not be null");
        }
        this.userId = userId;
        this.tokenHash = tokenHash;
        this.expiresAt = expiresAt;
        this.revoked = revoked;
        this.createdAt = createdAt != null ? createdAt : Instant.now();
    }

    public static RefreshToken issue(UUID userId, String tokenHash, Instant expiresAt) {
        return new RefreshToken(UUID.randomUUID(), userId, tokenHash, expiresAt, false, Instant.now());
    }

    public boolean isExpired(Instant now) {
        return !expiresAt.isAfter(now);
    }

    public boolean isUsable(Instant now) {
        return !revoked && !isExpired(now);
    }

    public void revoke() {
        this.revoked = true;
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getTokenHash() {
        return tokenHash;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public boolean isRevoked() {
        return revoked;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
