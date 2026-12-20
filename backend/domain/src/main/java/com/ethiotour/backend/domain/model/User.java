package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.domain.exception.DomainException;

import java.time.Instant;
import java.util.Locale;
import java.util.UUID;

/**
 * Framework-agnostic user account domain entity.
 */
public class User {

    private final UUID id;
    private String email;
    private String passwordHash;
    private String fullName;
    private Role role;
    private AccountStatus status;
    private final Instant createdAt;
    private Instant updatedAt;

    public User(
            UUID id,
            String email,
            String passwordHash,
            String fullName,
            Role role,
            AccountStatus status,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id != null ? id : UUID.randomUUID();
        this.email = normalizeEmail(email);
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Password hash must not be blank");
        }
        this.passwordHash = passwordHash;
        this.fullName = normalizeFullName(fullName);
        if (role == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Role must not be null");
        }
        this.role = role;
        this.status = status != null ? status : AccountStatus.ACTIVE;
        Instant now = Instant.now();
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static User registerVisitor(String email, String passwordHash, String fullName) {
        Instant now = Instant.now();
        return new User(UUID.randomUUID(), email, passwordHash, fullName, Role.VISITOR, AccountStatus.ACTIVE, now, now);
    }

    public static String normalizeEmail(String rawEmail) {
        if (rawEmail == null || rawEmail.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Email must not be blank");
        }
        return rawEmail.trim().toLowerCase(Locale.ROOT);
    }

    private static String normalizeFullName(String rawName) {
        if (rawName == null || rawName.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Full name must not be blank");
        }
        return rawName.trim();
    }

    public boolean isActive() {
        return status == AccountStatus.ACTIVE;
    }

    public void activate() {
        this.status = AccountStatus.ACTIVE;
        this.updatedAt = Instant.now();
    }

    public void deactivate() {
        this.status = AccountStatus.DEACTIVATED;
        this.updatedAt = Instant.now();
    }

    public void updateFullName(String fullName) {
        this.fullName = normalizeFullName(fullName);
        this.updatedAt = Instant.now();
    }

    public void updatePasswordHash(String newPasswordHash) {
        if (newPasswordHash == null || newPasswordHash.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Password hash must not be blank");
        }
        this.passwordHash = newPasswordHash;
        this.updatedAt = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getFullName() {
        return fullName;
    }

    public Role getRole() {
        return role;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
