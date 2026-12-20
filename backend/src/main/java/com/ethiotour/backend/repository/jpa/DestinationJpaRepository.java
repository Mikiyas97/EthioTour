package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.DestinationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface DestinationJpaRepository extends JpaRepository<DestinationEntity, UUID>, JpaSpecificationExecutor<DestinationEntity> {

    Optional<DestinationEntity> findBySlug(String slug);

    Optional<DestinationEntity> findByCodeIgnoreCase(String code);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);

    boolean existsByCodeIgnoreCase(String code);

    boolean existsByCodeIgnoreCaseAndIdNot(String code, UUID id);

    @Query("SELECT COUNT(DISTINCT d.region) FROM DestinationEntity d")
    long countDistinctRegions();
}
