package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.FoodCultureEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface FoodCultureJpaRepository extends JpaRepository<FoodCultureEntity, UUID>, JpaSpecificationExecutor<FoodCultureEntity> {

    Optional<FoodCultureEntity> findBySlug(String slug);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);
}
