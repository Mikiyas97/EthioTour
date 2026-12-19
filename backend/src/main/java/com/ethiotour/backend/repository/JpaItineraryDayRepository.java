package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.ItineraryDay;
import com.ethiotour.backend.repository.entity.ItineraryDayEntity;
import com.ethiotour.backend.repository.jpa.DestinationJpaRepository;
import com.ethiotour.backend.repository.jpa.ItineraryDayJpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link ItineraryDayRepository}.
 */
@Repository
public class JpaItineraryDayRepository implements ItineraryDayRepository {

    private final ItineraryDayJpaRepository itineraryDayJpaRepository;
    private final DestinationJpaRepository destinationJpaRepository;

    public JpaItineraryDayRepository(
            ItineraryDayJpaRepository itineraryDayJpaRepository,
            DestinationJpaRepository destinationJpaRepository
    ) {
        this.itineraryDayJpaRepository = itineraryDayJpaRepository;
        this.destinationJpaRepository = destinationJpaRepository;
    }

    @Override
    public ItineraryDay save(ItineraryDay day) {
        return itineraryDayJpaRepository.save(ItineraryDayEntity.fromDomain(day)).toDomain();
    }

    @Override
    public List<ItineraryDay> findByItineraryId(UUID itineraryId) {
        return itineraryDayJpaRepository.findByItineraryIdOrderByDayNumberAsc(itineraryId).stream()
                .map(ItineraryDayEntity::toDomain)
                .toList();
    }

    @Override
    public Optional<ItineraryDay> findByIdAndItineraryId(UUID id, UUID itineraryId) {
        return itineraryDayJpaRepository.findByIdAndItineraryId(id, itineraryId)
                .map(ItineraryDayEntity::toDomain);
    }

    @Override
    public boolean existsByItineraryIdAndDayNumber(UUID itineraryId, int dayNumber) {
        return itineraryDayJpaRepository.existsByItineraryIdAndDayNumber(itineraryId, dayNumber);
    }

    @Override
    public boolean existsByItineraryIdAndDayDate(UUID itineraryId, LocalDate dayDate) {
        return itineraryDayJpaRepository.existsByItineraryIdAndDayDate(itineraryId, dayDate);
    }

    @Override
    public boolean existsByItineraryIdAndDayNumberAndIdNot(UUID itineraryId, int dayNumber, UUID excludeId) {
        return itineraryDayJpaRepository.existsByItineraryIdAndDayNumberAndIdNot(itineraryId, dayNumber, excludeId);
    }

    @Override
    public boolean existsByItineraryIdAndDayDateAndIdNot(UUID itineraryId, LocalDate dayDate, UUID excludeId) {
        return itineraryDayJpaRepository.existsByItineraryIdAndDayDateAndIdNot(itineraryId, dayDate, excludeId);
    }

    @Override
    public boolean destinationExists(UUID destinationId) {
        return destinationJpaRepository.existsById(destinationId);
    }

    @Override
    public void deleteById(UUID id) {
        itineraryDayJpaRepository.deleteById(id);
    }
}
