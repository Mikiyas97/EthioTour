package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.exception.DomainException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.UUID;

/**
 * Framework-agnostic trip budget domain model attached to an {@link Itinerary}.
 */
public class TripBudget {

    public static final int MAX_NOTES_LENGTH = 1000;

    private final UUID id;
    private final UUID itineraryId;
    private final UUID userId;
    private PreferredCurrency currency;
    private BigDecimal totalBudget;
    private String notes;
    private final Instant createdAt;
    private Instant updatedAt;

    public TripBudget(
            UUID id,
            UUID itineraryId,
            UUID userId,
            PreferredCurrency currency,
            BigDecimal totalBudget,
            String notes,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id != null ? id : UUID.randomUUID();
        if (itineraryId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Itinerary ID must not be null");
        }
        if (userId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "User ID must not be null");
        }
        this.itineraryId = itineraryId;
        this.userId = userId;
        this.currency = currency != null ? currency : PreferredCurrency.USD;
        this.totalBudget = normalizeAmount(totalBudget, "Total budget");
        this.notes = normalizeOptional(notes, "Notes", MAX_NOTES_LENGTH);
        Instant now = Instant.now();
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static TripBudget create(
            UUID itineraryId,
            UUID userId,
            PreferredCurrency currency,
            BigDecimal totalBudget,
            String notes
    ) {
        Instant now = Instant.now();
        return new TripBudget(
                UUID.randomUUID(),
                itineraryId,
                userId,
                currency,
                totalBudget,
                notes,
                now,
                now
        );
    }

    public void update(PreferredCurrency currency, BigDecimal totalBudget, String notes) {
        this.currency = currency != null ? currency : this.currency;
        this.totalBudget = normalizeAmount(totalBudget, "Total budget");
        this.notes = normalizeOptional(notes, "Notes", MAX_NOTES_LENGTH);
        this.updatedAt = Instant.now();
    }

    public boolean isOwnedBy(UUID candidateUserId) {
        return candidateUserId != null && userId.equals(candidateUserId);
    }

    private static BigDecimal normalizeAmount(BigDecimal value, String fieldName) {
        if (value == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " is required");
        }
        if (value.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " must be 0 or greater");
        }
        return value.setScale(2, RoundingMode.HALF_UP);
    }

    private static String normalizeOptional(String value, String fieldName, int maxLength) {
        if (value == null || value.isBlank()) {
            return null;
        }
        String trimmed = value.trim();
        if (trimmed.length() > maxLength) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    fieldName + " must not exceed " + maxLength + " characters"
            );
        }
        return trimmed;
    }

    public UUID getId() {
        return id;
    }

    public UUID getItineraryId() {
        return itineraryId;
    }

    public UUID getUserId() {
        return userId;
    }

    public PreferredCurrency getCurrency() {
        return currency;
    }

    public BigDecimal getTotalBudget() {
        return totalBudget;
    }

    public String getNotes() {
        return notes;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
