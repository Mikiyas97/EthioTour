package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.ItineraryEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ItineraryJpaRepository extends JpaRepository<ItineraryEntity, UUID> {

    List<ItineraryEntity> findByUserIdOrderByCreatedAtDesc(UUID userId);

    Page<ItineraryEntity> findByUserId(UUID userId, Pageable pageable);

    Optional<ItineraryEntity> findByIdAndUserId(UUID id, UUID userId);

    boolean existsByIdAndUserId(UUID id, UUID userId);
}
