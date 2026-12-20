package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.TripBudgetItem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Persistence boundary for trip budget line items.
 */
public interface TripBudgetItemRepository {

    TripBudgetItem save(TripBudgetItem item);

    List<TripBudgetItem> findByBudgetId(UUID budgetId);

    Optional<TripBudgetItem> findByIdAndBudgetId(UUID id, UUID budgetId);

    void deleteById(UUID id);
}
