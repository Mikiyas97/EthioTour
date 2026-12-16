package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.BookingStatus;
import com.ethiotour.backend.domain.enums.BookingType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Framework-agnostic domain model representing a simulated tour or accommodation booking.
 */
public class Booking {

    private final UUID id;
    private final String referenceCode;
    private final BookingType type;
    private final UUID userId;
    private final UUID itemId;
    private final String itemTitle;
    private BookingStatus status;
    private final BigDecimal totalPriceEtb;
    private final String contactName;
    private final String contactEmail;
    private final String contactPhone;
    private final LocalDate travelDate;
    private final Integer travelers;
    private final String notes;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final Integer nights;
    private final Integer guests;
    private final UUID roomId;
    private final String roomName;
    private final Instant createdAt;
    private Instant updatedAt;

    public Booking(
            UUID id,
            String referenceCode,
            BookingType type,
            UUID userId,
            UUID itemId,
            String itemTitle,
            BookingStatus status,
            BigDecimal totalPriceEtb,
            String contactName,
            String contactEmail,
            String contactPhone,
            LocalDate travelDate,
            Integer travelers,
            String notes,
            LocalDate checkIn,
            LocalDate checkOut,
            Integer nights,
            Integer guests,
            UUID roomId,
            String roomName,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id != null ? id : UUID.randomUUID();
        this.referenceCode = requireNonBlank(referenceCode, "Reference code");
        if (type == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Booking type is required");
        }
        if (userId == null || itemId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "User ID and item ID are required");
        }
        this.type = type;
        this.userId = userId;
        this.itemId = itemId;
        this.itemTitle = requireNonBlank(itemTitle, "Item title");
        this.status = status != null ? status : BookingStatus.PENDING;
        if (totalPriceEtb == null || totalPriceEtb.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Total price must be zero or positive");
        }
        this.totalPriceEtb = totalPriceEtb.setScale(2, RoundingMode.HALF_UP);
        this.contactName = requireNonBlank(contactName, "Contact name");
        this.contactEmail = requireNonBlank(contactEmail, "Contact email");
        this.contactPhone = normalizeOptional(contactPhone);
        this.travelDate = travelDate;
        this.travelers = travelers;
        this.notes = normalizeOptional(notes);
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.nights = nights;
        this.guests = guests;
        this.roomId = roomId;
        this.roomName = normalizeOptional(roomName);
        Instant now = Instant.now();
        this.createdAt = createdAt != null ? createdAt : now;
        this.updatedAt = updatedAt != null ? updatedAt : this.createdAt;
    }

    public static Booking createTourBooking(
            UUID userId,
            UUID tourId,
            String tourTitle,
            BigDecimal pricePerPersonEtb,
            LocalDate travelDate,
            int travelers,
            String contactName,
            String contactEmail,
            String contactPhone,
            String notes
    ) {
        if (travelDate == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Travel date is required");
        }
        if (travelers < 1 || travelers > 50) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Travelers must be between 1 and 50");
        }
        BigDecimal unit = pricePerPersonEtb != null ? pricePerPersonEtb : BigDecimal.ZERO;
        BigDecimal total = unit.multiply(BigDecimal.valueOf(travelers)).setScale(2, RoundingMode.HALF_UP);
        Instant now = Instant.now();
        return new Booking(
                UUID.randomUUID(),
                generateReference("ET-TR"),
                BookingType.TOUR,
                userId,
                tourId,
                tourTitle,
                BookingStatus.PENDING,
                total,
                contactName,
                contactEmail,
                contactPhone,
                travelDate,
                travelers,
                notes,
                null,
                null,
                null,
                null,
                null,
                null,
                now,
                now
        );
    }

    public static Booking createHotelBooking(
            UUID userId,
            UUID hotelId,
            String hotelName,
            UUID roomId,
            String roomName,
            BigDecimal nightlyRateEtb,
            LocalDate checkIn,
            LocalDate checkOut,
            int guests,
            String contactName,
            String contactEmail,
            String contactPhone
    ) {
        if (checkIn == null || checkOut == null || !checkOut.isAfter(checkIn)) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Check-out date must be after check-in date");
        }
        if (guests < 1 || guests > 20) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Guests must be between 1 and 20");
        }
        int nights = Math.toIntExact(ChronoUnit.DAYS.between(checkIn, checkOut));
        BigDecimal rate = nightlyRateEtb != null ? nightlyRateEtb : BigDecimal.ZERO;
        BigDecimal total = rate.multiply(BigDecimal.valueOf(nights)).setScale(2, RoundingMode.HALF_UP);
        Instant now = Instant.now();
        return new Booking(
                UUID.randomUUID(),
                generateReference("ET-HT"),
                BookingType.HOTEL,
                userId,
                hotelId,
                hotelName,
                BookingStatus.PENDING,
                total,
                contactName,
                contactEmail,
                contactPhone,
                null,
                null,
                null,
                checkIn,
                checkOut,
                nights,
                guests,
                roomId,
                roomName,
                now,
                now
        );
    }

    public void cancelByOwner(UUID actorUserId) {
        if (!userId.equals(actorUserId)) {
            throw new DomainException(DomainErrorCode.FORBIDDEN, "You can only cancel your own bookings");
        }
        if (status != BookingStatus.PENDING && status != BookingStatus.CONFIRMED) {
            throw new DomainException(
                    DomainErrorCode.BUSINESS_RULE_VIOLATION,
                    "Only pending or confirmed bookings can be cancelled"
            );
        }
        this.status = BookingStatus.CANCELLED;
        this.updatedAt = Instant.now();
    }

    public void updateStatus(BookingStatus nextStatus) {
        if (nextStatus == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Booking status is required");
        }
        this.status = nextStatus;
        this.updatedAt = Instant.now();
    }

    private static String generateReference(String prefix) {
        int suffix = ThreadLocalRandom.current().nextInt(1000, 10000);
        return prefix + "-" + suffix;
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " is required");
        }
        return value.trim();
    }

    private static String normalizeOptional(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }

    public UUID getId() {
        return id;
    }

    public String getReferenceCode() {
        return referenceCode;
    }

    public BookingType getType() {
        return type;
    }

    public UUID getUserId() {
        return userId;
    }

    public UUID getItemId() {
        return itemId;
    }

    public String getItemTitle() {
        return itemTitle;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public BigDecimal getTotalPriceEtb() {
        return totalPriceEtb;
    }

    public String getContactName() {
        return contactName;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public Integer getTravelers() {
        return travelers;
    }

    public String getNotes() {
        return notes;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public Integer getNights() {
        return nights;
    }

    public Integer getGuests() {
        return guests;
    }

    public UUID getRoomId() {
        return roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
