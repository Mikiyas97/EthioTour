package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.TripBudgetItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TripBudgetItemJpaRepository extends JpaRepository<TripBudgetItemEntity, UUID> {

    List<TripBudgetItemEntity> findByBudgetIdOrderByCreatedAtAsc(UUID budgetId);

    Optional<TripBudgetItemEntity> findByIdAndBudgetId(UUID id, UUID budgetId);
}
