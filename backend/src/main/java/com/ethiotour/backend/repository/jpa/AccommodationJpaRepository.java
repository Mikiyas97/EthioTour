package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.AccommodationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface AccommodationJpaRepository extends JpaRepository<AccommodationEntity, UUID>, JpaSpecificationExecutor<AccommodationEntity> {

    Optional<AccommodationEntity> findBySlug(String slug);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);
}
