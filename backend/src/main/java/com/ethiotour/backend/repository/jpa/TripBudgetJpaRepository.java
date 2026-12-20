package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.TripBudgetEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TripBudgetJpaRepository extends JpaRepository<TripBudgetEntity, UUID> {

    Optional<TripBudgetEntity> findByItineraryId(UUID itineraryId);
}
