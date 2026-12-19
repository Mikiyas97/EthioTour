package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Framework-agnostic domain model representing a visitor's planned trip itinerary.
 */
public class Trip {

    private final UUID id;
    private final UUID userId;
    private String title;
    private LocalDate startDate;
    private LocalDate endDate;
    private String notes;
    private final List<TripItem> items;
    private final Instant createdAt;
    private Instant updatedAt;

    public Trip(
            UUID id,
            UUID userId,
            String title,
            LocalDate startDate,
            LocalDate endDate,
            String notes,
            List<TripItem> items,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id != null ? id : UUID.randomUUID();
        if (userId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "User ID must not be null");
        }
        if (title == null || title.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Trip title is required");
        }
        if (startDate != null && endDate != null && endDate.isBefore(startDate)) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Trip end date cannot be before start date");
        }
        this.userId = userId;
        this.title = title.trim();
        this.startDate = startDate;
        this.endDate = endDate;
        this.notes = notes == null || notes.isBlank() ? null : notes.trim();
        this.items = items == null ? new ArrayList<>() : new ArrayList<>(items);
        Instant now = Instant.now();
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static Trip create(UUID userId, String title, LocalDate startDate, LocalDate endDate, String notes) {
        Instant now = Instant.now();
        return new Trip(UUID.randomUUID(), userId, title, startDate, endDate, notes, List.of(), now, now);
    }

    public void updateDetails(String title, LocalDate startDate, LocalDate endDate, String notes) {
        if (title == null || title.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Trip title is required");
        }
        if (startDate != null && endDate != null && endDate.isBefore(startDate)) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Trip end date cannot be before start date");
        }
        this.title = title.trim();
        this.startDate = startDate;
        this.endDate = endDate;
        this.notes = notes == null || notes.isBlank() ? null : notes.trim();
        this.updatedAt = Instant.now();
    }

    public void addItem(ContentType contentType, UUID itemId, int dayNumber) {
        boolean duplicate = items.stream()
                .anyMatch(existing -> existing.getContentType() == contentType && existing.getItemId().equals(itemId));
        if (duplicate) {
            throw new DomainException(DomainErrorCode.CONFLICT, "Item is already in this trip");
        }
        items.add(new TripItem(UUID.randomUUID(), contentType, itemId, dayNumber));
        this.updatedAt = Instant.now();
    }

    public void removeItem(UUID tripItemId) {
        boolean removed = items.removeIf(item -> item.getId().equals(tripItemId));
        if (!removed) {
            throw new DomainException(DomainErrorCode.NOT_FOUND, "Trip item not found");
        }
        this.updatedAt = Instant.now();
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

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getNotes() {
        return notes;
    }

    public List<TripItem> getItems() {
        return List.copyOf(items);
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
