package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.ExperienceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface ExperienceJpaRepository extends JpaRepository<ExperienceEntity, UUID>, JpaSpecificationExecutor<ExperienceEntity> {

    Optional<ExperienceEntity> findBySlug(String slug);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);
}
