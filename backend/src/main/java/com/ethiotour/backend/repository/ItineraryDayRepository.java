package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.ItineraryDay;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for itinerary days.
 */
public interface ItineraryDayRepository {

    ItineraryDay save(ItineraryDay day);

    List<ItineraryDay> findByItineraryId(UUID itineraryId);

    Optional<ItineraryDay> findByIdAndItineraryId(UUID id, UUID itineraryId);

    boolean existsByItineraryIdAndDayNumber(UUID itineraryId, int dayNumber);

    boolean existsByItineraryIdAndDayDate(UUID itineraryId, LocalDate dayDate);

    boolean existsByItineraryIdAndDayNumberAndIdNot(UUID itineraryId, int dayNumber, UUID excludeId);

    boolean existsByItineraryIdAndDayDateAndIdNot(UUID itineraryId, LocalDate dayDate, UUID excludeId);

    boolean destinationExists(UUID destinationId);

    void deleteById(UUID id);
}
