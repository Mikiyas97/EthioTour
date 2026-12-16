package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.enums.BookingStatus;
import com.ethiotour.backend.domain.enums.BookingType;
import com.ethiotour.backend.domain.model.Booking;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "bookings")
public class BookingEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "reference_code", nullable = false, unique = true, length = 32)
    private String referenceCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "booking_type", nullable = false, length = 20)
    private BookingType type;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "item_id", nullable = false)
    private UUID itemId;

    @Column(name = "item_title", nullable = false, length = 200)
    private String itemTitle;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BookingStatus status;

    @Column(name = "total_price_etb", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalPriceEtb;

    @Column(name = "contact_name", nullable = false, length = 150)
    private String contactName;

    @Column(name = "contact_email", nullable = false, length = 255)
    private String contactEmail;

    @Column(name = "contact_phone", length = 40)
    private String contactPhone;

    @Column(name = "travel_date")
    private LocalDate travelDate;

    private Integer travelers;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "check_in")
    private LocalDate checkIn;

    @Column(name = "check_out")
    private LocalDate checkOut;

    private Integer nights;
    private Integer guests;

    @Column(name = "room_id")
    private UUID roomId;

    @Column(name = "room_name", length = 150)
    private String roomName;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected BookingEntity() {
    }

    public static BookingEntity fromDomain(Booking booking) {
        BookingEntity entity = new BookingEntity();
        entity.id = booking.getId();
        entity.referenceCode = booking.getReferenceCode();
        entity.type = booking.getType();
        entity.userId = booking.getUserId();
        entity.itemId = booking.getItemId();
        entity.itemTitle = booking.getItemTitle();
        entity.status = booking.getStatus();
        entity.totalPriceEtb = booking.getTotalPriceEtb();
        entity.contactName = booking.getContactName();
        entity.contactEmail = booking.getContactEmail();
        entity.contactPhone = booking.getContactPhone();
        entity.travelDate = booking.getTravelDate();
        entity.travelers = booking.getTravelers();
        entity.notes = booking.getNotes();
        entity.checkIn = booking.getCheckIn();
        entity.checkOut = booking.getCheckOut();
        entity.nights = booking.getNights();
        entity.guests = booking.getGuests();
        entity.roomId = booking.getRoomId();
        entity.roomName = booking.getRoomName();
        entity.createdAt = booking.getCreatedAt();
        entity.updatedAt = booking.getUpdatedAt();
        return entity;
    }

    public Booking toDomain() {
        return new Booking(
                id, referenceCode, type, userId, itemId, itemTitle, status, totalPriceEtb,
                contactName, contactEmail, contactPhone,
                travelDate, travelers, notes,
                checkIn, checkOut, nights, guests, roomId, roomName,
                createdAt, updatedAt
        );
    }
}
