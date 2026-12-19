package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;

import java.util.UUID;

/**
 * Represents a single catalog stop added to a visitor's trip itinerary.
 */
public class TripItem {

    private final UUID id;
    private final ContentType contentType;
    private final UUID itemId;
    private final int dayNumber;

    public TripItem(UUID id, ContentType contentType, UUID itemId, int dayNumber) {
        this.id = id != null ? id : UUID.randomUUID();
        if (contentType != ContentType.DESTINATION
                && contentType != ContentType.EXPERIENCE
                && contentType != ContentType.TOUR_PACKAGE
                && contentType != ContentType.ACCOMMODATION) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Trip items must reference DESTINATION, EXPERIENCE, TOUR_PACKAGE, or ACCOMMODATION"
            );
        }
        if (itemId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Trip item target ID must not be null");
        }
        if (dayNumber < 1) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Day number must be at least 1");
        }
        this.contentType = contentType;
        this.itemId = itemId;
        this.dayNumber = dayNumber;
    }

    public UUID getId() {
        return id;
    }

    public ContentType getContentType() {
        return contentType;
    }

    public UUID getItemId() {
        return itemId;
    }

    public int getDayNumber() {
        return dayNumber;
    }
}
