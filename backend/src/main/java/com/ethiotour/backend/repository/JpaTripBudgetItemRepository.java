package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.TripBudgetItem;
import com.ethiotour.backend.repository.entity.TripBudgetItemEntity;
import com.ethiotour.backend.repository.jpa.TripBudgetItemJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link TripBudgetItemRepository}.
 */
@Repository
public class JpaTripBudgetItemRepository implements TripBudgetItemRepository {

    private final TripBudgetItemJpaRepository tripBudgetItemJpaRepository;

    public JpaTripBudgetItemRepository(TripBudgetItemJpaRepository tripBudgetItemJpaRepository) {
        this.tripBudgetItemJpaRepository = tripBudgetItemJpaRepository;
    }

    @Override
    public TripBudgetItem save(TripBudgetItem item) {
        return tripBudgetItemJpaRepository.save(TripBudgetItemEntity.fromDomain(item)).toDomain();
    }

    @Override
    public List<TripBudgetItem> findByBudgetId(UUID budgetId) {
        return tripBudgetItemJpaRepository.findByBudgetIdOrderByCreatedAtAsc(budgetId).stream()
                .map(TripBudgetItemEntity::toDomain)
                .toList();
    }

    @Override
    public Optional<TripBudgetItem> findByIdAndBudgetId(UUID id, UUID budgetId) {
        return tripBudgetItemJpaRepository.findByIdAndBudgetId(id, budgetId)
                .map(TripBudgetItemEntity::toDomain);
    }

    @Override
    public void deleteById(UUID id) {
        tripBudgetItemJpaRepository.deleteById(id);
    }
}
