package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.TourPackageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface TourPackageJpaRepository extends JpaRepository<TourPackageEntity, UUID>, JpaSpecificationExecutor<TourPackageEntity> {

    Optional<TourPackageEntity> findBySlug(String slug);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);
}
