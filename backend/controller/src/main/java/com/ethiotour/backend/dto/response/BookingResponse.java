package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.enums.BookingStatus;
import com.ethiotour.backend.domain.enums.BookingType;
import com.ethiotour.backend.domain.model.Booking;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record BookingResponse(
        UUID id,
        String referenceCode,
        BookingType type,
        UUID userId,
        UUID itemId,
        String itemTitle,
        BookingStatus status,
        BigDecimal totalPriceEtb,
        ContactInfo contactInfo,
        TourDetails tourDetails,
        HotelDetails hotelDetails,
        Instant createdAt,
        Instant updatedAt
) {

    public static BookingResponse fromDomain(Booking booking) {
        ContactInfo contact = new ContactInfo(booking.getContactName(), booking.getContactEmail(), booking.getContactPhone());
        TourDetails tour = booking.getType() == BookingType.TOUR
                ? new TourDetails(booking.getTravelDate(), booking.getTravelers(), booking.getNotes())
                : null;
        HotelDetails hotel = booking.getType() == BookingType.HOTEL
                ? new HotelDetails(
                        booking.getCheckIn(),
                        booking.getCheckOut(),
                        booking.getNights(),
                        booking.getGuests(),
                        booking.getRoomId(),
                        booking.getRoomName()
                )
                : null;
        return new BookingResponse(
                booking.getId(),
                booking.getReferenceCode(),
                booking.getType(),
                booking.getUserId(),
                booking.getItemId(),
                booking.getItemTitle(),
                booking.getStatus(),
                booking.getTotalPriceEtb(),
                contact,
                tour,
                hotel,
                booking.getCreatedAt(),
                booking.getUpdatedAt()
        );
    }

    public record ContactInfo(String name, String email, String phone) {
    }

    public record TourDetails(LocalDate travelDate, Integer travelers, String notes) {
    }

    public record HotelDetails(LocalDate checkIn, LocalDate checkOut, Integer nights, Integer guests, UUID roomId, String roomName) {
    }
}
