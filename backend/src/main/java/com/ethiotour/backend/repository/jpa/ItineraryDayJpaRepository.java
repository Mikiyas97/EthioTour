package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.ItineraryDayEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ItineraryDayJpaRepository extends JpaRepository<ItineraryDayEntity, UUID> {

    List<ItineraryDayEntity> findByItineraryIdOrderByDayNumberAsc(UUID itineraryId);

    Optional<ItineraryDayEntity> findByIdAndItineraryId(UUID id, UUID itineraryId);

    boolean existsByItineraryIdAndDayNumber(UUID itineraryId, int dayNumber);

    boolean existsByItineraryIdAndDayDate(UUID itineraryId, LocalDate dayDate);

    boolean existsByItineraryIdAndDayNumberAndIdNot(UUID itineraryId, int dayNumber, UUID excludeId);

    boolean existsByItineraryIdAndDayDateAndIdNot(UUID itineraryId, LocalDate dayDate, UUID excludeId);
}
