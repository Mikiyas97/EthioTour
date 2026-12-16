package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.BookingStatus;
import com.ethiotour.backend.domain.model.Booking;
import com.ethiotour.backend.service.repository.AccommodationRepository;
import com.ethiotour.backend.service.repository.BookingRepository;
import com.ethiotour.backend.service.repository.DestinationRepository;
import com.ethiotour.backend.service.repository.TourPackageRepository;
import com.ethiotour.backend.service.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Aggregates live KPI metrics and recent bookings for the Admin Overview dashboard.
 */
@Service
public class AdminDashboardService {

    private final DestinationRepository destinationRepository;
    private final TourPackageRepository tourPackageRepository;
    private final AccommodationRepository accommodationRepository;
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;

    public AdminDashboardService(
            DestinationRepository destinationRepository,
            TourPackageRepository tourPackageRepository,
            AccommodationRepository accommodationRepository,
            UserRepository userRepository,
            BookingRepository bookingRepository
    ) {
        this.destinationRepository = destinationRepository;
        this.tourPackageRepository = tourPackageRepository;
        this.accommodationRepository = accommodationRepository;
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
    }

    @Transactional(readOnly = true)
    public DashboardOverview getOverview() {
        return new DashboardOverview(
                destinationRepository.countAll(),
                tourPackageRepository.countPublished(),
                accommodationRepository.countAll(),
                userRepository.countAll(),
                bookingRepository.countByStatus(BookingStatus.PENDING),
                bookingRepository.countByStatus(BookingStatus.CONFIRMED),
                bookingRepository.sumConfirmedAndCompletedAmount(),
                bookingRepository.findRecent(6)
        );
    }

    public record DashboardOverview(
            long totalDestinations,
            long activeTours,
            long hotelsListed,
            long registeredUsers,
            long pendingBookings,
            long confirmedBookings,
            BigDecimal confirmedVolumeEtb,
            List<Booking> recentBookings
    ) {
    }
}
