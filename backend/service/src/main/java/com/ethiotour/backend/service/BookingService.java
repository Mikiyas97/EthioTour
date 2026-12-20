package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.BookingStatus;
import com.ethiotour.backend.domain.enums.BookingType;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.model.Accommodation;
import com.ethiotour.backend.domain.model.Booking;
import com.ethiotour.backend.domain.model.TourPackage;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.domain.valueobject.HotelRoom;
import com.ethiotour.backend.domain.valueobject.PackagePricingCalculator;
import com.ethiotour.backend.service.repository.AccommodationRepository;
import com.ethiotour.backend.service.repository.BookingRepository;
import com.ethiotour.backend.service.repository.TourPackageRepository;
import com.ethiotour.backend.service.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Coordinates simulated tour and hotel bookings for visitors and administrators.
 */
@Service
public class BookingService {

    private static final int MAX_PAGE_SIZE = 100;

    private final BookingRepository bookingRepository;
    private final TourPackageRepository tourPackageRepository;
    private final AccommodationRepository accommodationRepository;
    private final UserRepository userRepository;

    public BookingService(
            BookingRepository bookingRepository,
            TourPackageRepository tourPackageRepository,
            AccommodationRepository accommodationRepository,
            UserRepository userRepository
    ) {
        this.bookingRepository = bookingRepository;
        this.tourPackageRepository = tourPackageRepository;
        this.accommodationRepository = accommodationRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Booking createTourBooking(
            UUID userId,
            UUID tourPackageId,
            LocalDate travelDate,
            int travelers,
            String contactName,
            String contactEmail,
            String contactPhone,
            String notes
    ) {
        User user = requireActiveUser(userId);
        TourPackage tour = tourPackageRepository.findById(tourPackageId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Tour package not found: " + tourPackageId));

        String effectiveName = resolveNonBlank(contactName, user.getFullName());
        String effectiveEmail = resolveNonBlank(contactEmail, user.getEmail());

        Booking booking = Booking.createTourBooking(
                userId,
                tour.id(),
                tour.name(),
                tour.effectivePricePerPersonEtb(),
                travelDate,
                travelers,
                effectiveName,
                effectiveEmail,
                contactPhone,
                notes
        );
        return bookingRepository.save(booking);
    }

    @Transactional
    public Booking createHotelBooking(
            UUID userId,
            UUID accommodationId,
            UUID roomId,
            LocalDate checkIn,
            LocalDate checkOut,
            int guests,
            String contactName,
            String contactEmail,
            String contactPhone
    ) {
        User user = requireActiveUser(userId);
        Accommodation hotel = accommodationRepository.findById(accommodationId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Accommodation not found: " + accommodationId));

        HotelRoom selectedRoom = resolveRoom(hotel, roomId);
        if (selectedRoom != null && checkIn != null && checkOut != null && checkOut.isAfter(checkIn)) {
            if (selectedRoom.availableCount() <= 0) {
                throw new DomainException(DomainErrorCode.CONFLICT, "This room type is currently unavailable");
            }
            long overlapping = bookingRepository.countOverlappingActiveRoomBookings(
                    hotel.id(), selectedRoom.id(), checkIn, checkOut
            );
            if (overlapping >= selectedRoom.availableCount()) {
                throw new DomainException(
                        DomainErrorCode.CONFLICT,
                        "All rooms of this type are booked for the selected dates"
                );
            }
        }
        BigDecimal nightlyEtb = selectedRoom != null
                ? selectedRoom.pricePerNightEtb()
                : (hotel.minPriceEtb() != null && hotel.minPriceEtb().compareTo(BigDecimal.ZERO) > 0
                        ? hotel.minPriceEtb()
                        : hotel.nightlyRateUsd().multiply(PackagePricingCalculator.DEFAULT_USD_TO_ETB_RATE));
        String roomName = selectedRoom != null ? selectedRoom.name() : "Standard Room";
        UUID resolvedRoomId = selectedRoom != null ? selectedRoom.id() : null;

        String effectiveName = resolveNonBlank(contactName, user.getFullName());
        String effectiveEmail = resolveNonBlank(contactEmail, user.getEmail());

        Booking booking = Booking.createHotelBooking(
                userId,
                hotel.id(),
                hotel.name(),
                resolvedRoomId,
                roomName,
                nightlyEtb,
                checkIn,
                checkOut,
                guests,
                effectiveName,
                effectiveEmail,
                contactPhone
        );
        return bookingRepository.save(booking);
    }

    @Transactional(readOnly = true)
    public Page<Booking> listUserBookings(UUID userId, BookingType type, int page, int size) {
        Pageable pageable = buildPageable(page, size);
        return bookingRepository.findByUserId(userId, type, pageable);
    }

    @Transactional(readOnly = true)
    public Booking getUserBooking(UUID userId, UUID bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Booking not found: " + bookingId));
        if (!booking.getUserId().equals(userId)) {
            throw new DomainException(DomainErrorCode.FORBIDDEN, "You do not have permission to access this booking");
        }
        return booking;
    }

    @Transactional
    public Booking cancelUserBooking(UUID userId, UUID bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Booking not found: " + bookingId));
        booking.cancelByOwner(userId);
        return bookingRepository.save(booking);
    }

    @Transactional(readOnly = true)
    public Page<Booking> listAllBookings(BookingType type, BookingStatus status, String query, int page, int size) {
        Pageable pageable = buildPageable(page, size);
        String normalizedQuery = (query == null || query.isBlank()) ? null : query.trim();
        return bookingRepository.findAllFiltered(type, status, normalizedQuery, pageable);
    }

    @Transactional(readOnly = true)
    public Booking getBookingById(UUID bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Booking not found: " + bookingId));
    }

    @Transactional
    public Booking updateBookingStatus(UUID bookingId, BookingStatus status) {
        Booking booking = getBookingById(bookingId);
        booking.updateStatus(status);
        return bookingRepository.save(booking);
    }

    private HotelRoom resolveRoom(Accommodation hotel, UUID roomId) {
        if (hotel.rooms().isEmpty()) {
            return null;
        }
        if (roomId == null) {
            return hotel.rooms().getFirst();
        }
        return hotel.rooms().stream()
                .filter(room -> room.id().equals(roomId))
                .findFirst()
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "Room option not found: " + roomId));
    }

    private User requireActiveUser(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new DomainException(DomainErrorCode.NOT_FOUND, "User account not found"));
    }

    private String resolveNonBlank(String candidate, String fallback) {
        return (candidate == null || candidate.isBlank()) ? fallback : candidate.trim();
    }

    private Pageable buildPageable(int page, int size) {
        if (page < 0) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Page index must be 0 or greater");
        }
        if (size < 1 || size > MAX_PAGE_SIZE) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Page size must be between 1 and " + MAX_PAGE_SIZE);
        }
        return PageRequest.of(page, size, Sort.by(Sort.Order.desc("createdAt"), Sort.Order.asc("id")));
    }
}
