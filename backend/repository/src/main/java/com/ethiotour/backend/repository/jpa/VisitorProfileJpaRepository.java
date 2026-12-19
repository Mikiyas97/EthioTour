package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.VisitorProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface VisitorProfileJpaRepository extends JpaRepository<VisitorProfileEntity, UUID> {

    Optional<VisitorProfileEntity> findByUserId(UUID userId);
}
