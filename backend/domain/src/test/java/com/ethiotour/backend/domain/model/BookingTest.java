package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.BookingStatus;
import com.ethiotour.backend.domain.enums.BookingType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BookingTest {

    @Test
    void createTourBookingComputesTotalAndReferenceCode() {
        Booking booking = Booking.createTourBooking(
                UUID.randomUUID(),
                UUID.randomUUID(),
                "Northern Historic Circuit",
                new BigDecimal("48500.00"),
                LocalDate.of(2027, 1, 15),
                2,
                "Abebe Bikila",
                "abebe@example.com",
                "+251911000000",
                "Window seat"
        );

        assertThat(booking.getType()).isEqualTo(BookingType.TOUR);
        assertThat(booking.getStatus()).isEqualTo(BookingStatus.PENDING);
        assertThat(booking.getReferenceCode()).startsWith("ET-TR-");
        assertThat(booking.getTotalPriceEtb()).isEqualByComparingTo("97000.00");
    }

    @Test
    void createHotelBookingCalculatesNightsAndRejectsInvalidDates() {
        UUID userId = UUID.randomUUID();
        UUID hotelId = UUID.randomUUID();
        UUID roomId = UUID.randomUUID();

        Booking booking = Booking.createHotelBooking(
                userId, hotelId, "Simien Lodge", roomId, "Standard Room",
                new BigDecimal("7250.00"),
                LocalDate.of(2027, 2, 10),
                LocalDate.of(2027, 2, 13),
                2, "Abebe", "abebe@example.com", null
        );

        assertThat(booking.getNights()).isEqualTo(3);
        assertThat(booking.getTotalPriceEtb()).isEqualByComparingTo("21750.00");
        assertThat(booking.getReferenceCode()).startsWith("ET-HT-");

        assertThatThrownBy(() -> Booking.createHotelBooking(
                userId, hotelId, "Simien Lodge", roomId, "Standard Room",
                new BigDecimal("7250.00"),
                LocalDate.of(2027, 2, 13),
                LocalDate.of(2027, 2, 10),
                2, "Abebe", "abebe@example.com", null
        )).isInstanceOf(DomainException.class)
                .extracting("errorCode")
                .isEqualTo(DomainErrorCode.VALIDATION_ERROR);
    }

    @Test
    void cancelByOwnerEnforcesOwnershipAndAllowedStates() {
        UUID ownerId = UUID.randomUUID();
        Booking booking = Booking.createTourBooking(
                ownerId, UUID.randomUUID(), "Danakil",
                new BigDecimal("34000"), LocalDate.of(2027, 2, 4), 1,
                "Elena", "elena@example.com", null, null
        );

        assertThatThrownBy(() -> booking.cancelByOwner(UUID.randomUUID()))
                .isInstanceOf(DomainException.class)
                .extracting("errorCode")
                .isEqualTo(DomainErrorCode.FORBIDDEN);

        booking.cancelByOwner(ownerId);
        assertThat(booking.getStatus()).isEqualTo(BookingStatus.CANCELLED);

        assertThatThrownBy(() -> booking.cancelByOwner(ownerId))
                .isInstanceOf(DomainException.class)
                .extracting("errorCode")
                .isEqualTo(DomainErrorCode.BUSINESS_RULE_VIOLATION);
    }
}
