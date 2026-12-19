package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Framework-agnostic domain model representing a scheduled day within an {@link Itinerary}.
 */
public class ItineraryDay {

    public static final int MAX_TITLE_LENGTH = 180;
    public static final int MAX_LOCATION_LENGTH = 180;
    public static final int MAX_NOTES_LENGTH = 2000;

    private final UUID id;
    private final UUID itineraryId;
    private int dayNumber;
    private LocalDate dayDate;
    private String title;
    private String location;
    private String notes;
    private UUID destinationId;
    private final Instant createdAt;
    private Instant updatedAt;

    public ItineraryDay(
            UUID id,
            UUID itineraryId,
            int dayNumber,
            LocalDate dayDate,
            String title,
            String location,
            String notes,
            UUID destinationId,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id != null ? id : UUID.randomUUID();
        if (itineraryId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Itinerary ID must not be null");
        }
        this.itineraryId = itineraryId;
        validateDayNumber(dayNumber);
        if (dayDate == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Day date is required");
        }
        this.dayNumber = dayNumber;
        this.dayDate = dayDate;
        this.title = normalizeRequired(title, "Title", MAX_TITLE_LENGTH);
        this.location = normalizeOptional(location, "Location", MAX_LOCATION_LENGTH);
        this.notes = normalizeOptional(notes, "Notes", MAX_NOTES_LENGTH);
        this.destinationId = destinationId;
        Instant now = Instant.now();
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static ItineraryDay create(
            Itinerary itinerary,
            int dayNumber,
            LocalDate dayDate,
            String title,
            String location,
            String notes,
            UUID destinationId
    ) {
        if (itinerary == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Itinerary must not be null");
        }
        Instant now = Instant.now();
        ItineraryDay day = new ItineraryDay(
                UUID.randomUUID(),
                itinerary.getId(),
                dayNumber,
                dayDate,
                title,
                location,
                notes,
                destinationId,
                now,
                now
        );
        day.validateAgainst(itinerary);
        return day;
    }

    public void updateDetails(
            Itinerary itinerary,
            int dayNumber,
            LocalDate dayDate,
            String title,
            String location,
            String notes,
            UUID destinationId
    ) {
        validateDayNumber(dayNumber);
        if (dayDate == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Day date is required");
        }
        this.dayNumber = dayNumber;
        this.dayDate = dayDate;
        this.title = normalizeRequired(title, "Title", MAX_TITLE_LENGTH);
        this.location = normalizeOptional(location, "Location", MAX_LOCATION_LENGTH);
        this.notes = normalizeOptional(notes, "Notes", MAX_NOTES_LENGTH);
        this.destinationId = destinationId;
        validateAgainst(itinerary);
        this.updatedAt = Instant.now();
    }

    public void validateAgainst(Itinerary itinerary) {
        if (itinerary == null || !itineraryId.equals(itinerary.getId())) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Itinerary day does not belong to the specified itinerary");
        }
        if (!itinerary.containsDate(dayDate)) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Day date " + dayDate + " must fall within itinerary dates "
                            + itinerary.getStartDate() + " to " + itinerary.getEndDate()
            );
        }
        if (dayNumber > itinerary.totalDays()) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Day number " + dayNumber + " exceeds itinerary duration of " + itinerary.totalDays() + " day(s)"
            );
        }
    }

    private static void validateDayNumber(int dayNumber) {
        if (dayNumber < 1) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Day number must be 1 or greater");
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

    public UUID getItineraryId() {
        return itineraryId;
    }

    public int getDayNumber() {
        return dayNumber;
    }

    public LocalDate getDayDate() {
        return dayDate;
    }

    public String getTitle() {
        return title;
    }

    public String getLocation() {
        return location;
    }

    public String getNotes() {
        return notes;
    }

    public UUID getDestinationId() {
        return destinationId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
