package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.enums.BookingStatus;
import com.ethiotour.backend.domain.enums.BookingType;
import com.ethiotour.backend.domain.model.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for simulated tour and hotel bookings.
 */
public interface BookingRepository {

    Booking save(Booking booking);

    Optional<Booking> findById(UUID id);

    Page<Booking> findByUserId(UUID userId, BookingType type, Pageable pageable);

    List<Booking> findAllByUserId(UUID userId);

    Page<Booking> findAllFiltered(BookingType type, BookingStatus status, String query, Pageable pageable);

    long countAll();

    long countByStatus(BookingStatus status);

    BigDecimal sumConfirmedAndCompletedAmount();

    List<Booking> findRecent(int limit);

    Map<UUID, Long> countBookingsByUserIds(List<UUID> userIds);

    long countOverlappingActiveRoomBookings(UUID accommodationId, UUID roomId, LocalDate checkIn, LocalDate checkOut);
}
