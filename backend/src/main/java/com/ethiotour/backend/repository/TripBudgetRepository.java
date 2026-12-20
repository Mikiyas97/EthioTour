package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.TripBudget;

import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for trip budgets.
 */
public interface TripBudgetRepository {

    TripBudget save(TripBudget budget);

    Optional<TripBudget> findByItineraryId(UUID itineraryId);

    void deleteById(UUID id);
}
