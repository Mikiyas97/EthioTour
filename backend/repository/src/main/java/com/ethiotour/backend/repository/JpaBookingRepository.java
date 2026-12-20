package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.enums.BookingStatus;
import com.ethiotour.backend.domain.enums.BookingType;
import com.ethiotour.backend.domain.model.Booking;
import com.ethiotour.backend.repository.entity.BookingEntity;
import com.ethiotour.backend.repository.jpa.BookingJpaRepository;
import com.ethiotour.backend.repository.specification.CatalogSpecifications;
import com.ethiotour.backend.service.repository.BookingRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaBookingRepository implements BookingRepository {

    private final BookingJpaRepository bookingJpaRepository;

    public JpaBookingRepository(BookingJpaRepository bookingJpaRepository) {
        this.bookingJpaRepository = bookingJpaRepository;
    }

    @Override
    public Booking save(Booking booking) {
        return bookingJpaRepository.save(BookingEntity.fromDomain(booking)).toDomain();
    }

    @Override
    public Optional<Booking> findById(UUID id) {
        return bookingJpaRepository.findById(id).map(BookingEntity::toDomain);
    }

    @Override
    public Page<Booking> findByUserId(UUID userId, BookingType type, Pageable pageable) {
        Page<BookingEntity> results = (type == null)
                ? bookingJpaRepository.findByUserId(userId, pageable)
                : bookingJpaRepository.findByUserIdAndType(userId, type, pageable);
        return results.map(BookingEntity::toDomain);
    }

    @Override
    public List<Booking> findAllByUserId(UUID userId) {
        return bookingJpaRepository.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(BookingEntity::toDomain)
                .toList();
    }

    @Override
    public Page<Booking> findAllFiltered(BookingType type, BookingStatus status, String query, Pageable pageable) {
        Specification<BookingEntity> spec = CatalogSpecifications.combineAnd(
                CatalogSpecifications.equalValue("type", type),
                CatalogSpecifications.equalValue("status", status),
                CatalogSpecifications.searchText(query, "referenceCode", "itemTitle", "contactName", "contactEmail")
        );
        return bookingJpaRepository.findAll(spec, pageable).map(BookingEntity::toDomain);
    }

    @Override
    public long countAll() {
        return bookingJpaRepository.count();
    }

    @Override
    public long countByStatus(BookingStatus status) {
        return bookingJpaRepository.countByStatus(status);
    }

    @Override
    public BigDecimal sumConfirmedAndCompletedAmount() {
        BigDecimal sum = bookingJpaRepository.sumConfirmedAndCompletedAmount();
        return sum != null ? sum : BigDecimal.ZERO;
    }

    @Override
    public List<Booking> findRecent(int limit) {
        Pageable pageable = PageRequest.of(0, Math.max(1, limit), Sort.by(Sort.Order.desc("createdAt")));
        return bookingJpaRepository.findAll(pageable).getContent().stream()
                .map(BookingEntity::toDomain)
                .toList();
    }

    @Override
    public Map<UUID, Long> countBookingsByUserIds(List<UUID> userIds) {
        Map<UUID, Long> counts = new HashMap<>();
        if (userIds == null || userIds.isEmpty()) {
            return counts;
        }
        for (Object[] row : bookingJpaRepository.countBookingsByUserIds(userIds)) {
            counts.put((UUID) row[0], ((Number) row[1]).longValue());
        }
        return counts;
    }

    @Override
    public long countOverlappingActiveRoomBookings(UUID accommodationId, UUID roomId, LocalDate checkIn, LocalDate checkOut) {
        return bookingJpaRepository.countOverlappingActiveRoomBookings(accommodationId, roomId, checkIn, checkOut);
    }
}
