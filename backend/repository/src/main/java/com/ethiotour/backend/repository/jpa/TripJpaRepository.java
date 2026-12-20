package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.TripEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TripJpaRepository extends JpaRepository<TripEntity, UUID> {

    List<TripEntity> findByUserIdOrderByCreatedAtDesc(UUID userId);
}
