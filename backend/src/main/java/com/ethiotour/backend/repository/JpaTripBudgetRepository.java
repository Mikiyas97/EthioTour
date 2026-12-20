package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.TripBudget;
import com.ethiotour.backend.repository.entity.TripBudgetEntity;
import com.ethiotour.backend.repository.jpa.TripBudgetJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link TripBudgetRepository}.
 */
@Repository
public class JpaTripBudgetRepository implements TripBudgetRepository {

    private final TripBudgetJpaRepository tripBudgetJpaRepository;

    public JpaTripBudgetRepository(TripBudgetJpaRepository tripBudgetJpaRepository) {
        this.tripBudgetJpaRepository = tripBudgetJpaRepository;
    }

    @Override
    public TripBudget save(TripBudget budget) {
        return tripBudgetJpaRepository.save(TripBudgetEntity.fromDomain(budget)).toDomain();
    }

    @Override
    public Optional<TripBudget> findByItineraryId(UUID itineraryId) {
        return tripBudgetJpaRepository.findByItineraryId(itineraryId).map(TripBudgetEntity::toDomain);
    }

    @Override
    public void deleteById(UUID id) {
        tripBudgetJpaRepository.deleteById(id);
    }
}
