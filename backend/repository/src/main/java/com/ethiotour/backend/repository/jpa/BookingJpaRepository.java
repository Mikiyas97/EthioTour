package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.domain.enums.BookingStatus;
import com.ethiotour.backend.domain.enums.BookingType;
import com.ethiotour.backend.repository.entity.BookingEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface BookingJpaRepository extends JpaRepository<BookingEntity, UUID>, JpaSpecificationExecutor<BookingEntity> {

    Page<BookingEntity> findByUserId(UUID userId, Pageable pageable);

    Page<BookingEntity> findByUserIdAndType(UUID userId, BookingType type, Pageable pageable);

    List<BookingEntity> findByUserIdOrderByCreatedAtDesc(UUID userId);

    long countByStatus(BookingStatus status);

    @Query("SELECT COALESCE(SUM(b.totalPriceEtb), 0) FROM BookingEntity b WHERE b.status IN ('CONFIRMED', 'COMPLETED')")
    BigDecimal sumConfirmedAndCompletedAmount();

    @Query("SELECT b.userId, COUNT(b) FROM BookingEntity b WHERE b.userId IN :userIds GROUP BY b.userId")
    List<Object[]> countBookingsByUserIds(@Param("userIds") List<UUID> userIds);

    @Query("""
            SELECT COUNT(b) FROM BookingEntity b
            WHERE b.type = 'HOTEL'
              AND b.itemId = :accommodationId
              AND b.roomId = :roomId
              AND b.status IN ('PENDING', 'CONFIRMED')
              AND b.checkIn < :checkOut
              AND b.checkOut > :checkIn
            """)
    long countOverlappingActiveRoomBookings(
            @Param("accommodationId") UUID accommodationId,
            @Param("roomId") UUID roomId,
            @Param("checkIn") LocalDate checkIn,
            @Param("checkOut") LocalDate checkOut
    );
}
