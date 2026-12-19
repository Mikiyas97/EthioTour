package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.ItineraryStatus;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.exception.DomainException;

import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

/**
 * Framework-agnostic travel itinerary domain entity with date and field validation.
 */
public class Itinerary {

    public static final int MAX_TITLE_LENGTH = 180;
    public static final int MAX_DESCRIPTION_LENGTH = 1000;
    public static final long MAX_TRIP_DAYS = 365;

    private final UUID id;
    private final UUID userId;
    private String title;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private PreferredCurrency preferredCurrency;
    private ItineraryStatus status;
    private final Instant createdAt;
    private Instant updatedAt;

    public Itinerary(
            UUID id,
            UUID userId,
            String title,
            String description,
            LocalDate startDate,
            LocalDate endDate,
            PreferredCurrency preferredCurrency,
            ItineraryStatus status,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id != null ? id : UUID.randomUUID();
        if (userId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "User ID must not be null");
        }
        this.userId = userId;
        this.title = normalizeRequired(title, "Title", MAX_TITLE_LENGTH);
        this.description = normalizeOptional(description, "Description", MAX_DESCRIPTION_LENGTH);
        validateDateRange(startDate, endDate);
        this.startDate = startDate;
        this.endDate = endDate;
        this.preferredCurrency = preferredCurrency != null ? preferredCurrency : PreferredCurrency.USD;
        this.status = status != null ? status : ItineraryStatus.DRAFT;
        Instant now = Instant.now();
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static Itinerary create(
            UUID userId,
            String title,
            String description,
            LocalDate startDate,
            LocalDate endDate,
            PreferredCurrency preferredCurrency
    ) {
        Instant now = Instant.now();
        return new Itinerary(
                UUID.randomUUID(),
                userId,
                title,
                description,
                startDate,
                endDate,
                preferredCurrency,
                ItineraryStatus.DRAFT,
                now,
                now
        );
    }

    public void updateDetails(
            String title,
            String description,
            LocalDate startDate,
            LocalDate endDate,
            PreferredCurrency preferredCurrency,
            ItineraryStatus status
    ) {
        this.title = normalizeRequired(title, "Title", MAX_TITLE_LENGTH);
        this.description = normalizeOptional(description, "Description", MAX_DESCRIPTION_LENGTH);
        validateDateRange(startDate, endDate);
        this.startDate = startDate;
        this.endDate = endDate;
        this.preferredCurrency = preferredCurrency != null ? preferredCurrency : this.preferredCurrency;
        this.status = status != null ? status : this.status;
        this.updatedAt = Instant.now();
    }

    public boolean isOwnedBy(UUID candidateUserId) {
        return candidateUserId != null && userId.equals(candidateUserId);
    }

    public boolean containsDate(LocalDate date) {
        return date != null && !date.isBefore(startDate) && !date.isAfter(endDate);
    }

    public long totalDays() {
        return ChronoUnit.DAYS.between(startDate, endDate) + 1;
    }

    private static void validateDateRange(LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Start date and end date are required");
        }
        if (endDate.isBefore(startDate)) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "End date must not be before start date");
        }
        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        if (days > MAX_TRIP_DAYS) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Itinerary duration must not exceed " + MAX_TRIP_DAYS + " days"
            );
        }
    }

    private static String normalizeRequired(String value, String fieldName, int maxLength) {
        if (value == null || value.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " must not be blank");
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

    public UUID getUserId() {
        return userId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public PreferredCurrency getPreferredCurrency() {
        return preferredCurrency;
    }

    public ItineraryStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
