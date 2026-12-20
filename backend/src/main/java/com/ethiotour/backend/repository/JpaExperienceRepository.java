package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.Experience;
import com.ethiotour.backend.repository.entity.ExperienceEntity;
import com.ethiotour.backend.repository.jpa.ExperienceJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link ExperienceRepository}.
 */
@Repository
public class JpaExperienceRepository implements ExperienceRepository {

    private final ExperienceJpaRepository experienceJpaRepository;

    public JpaExperienceRepository(ExperienceJpaRepository experienceJpaRepository) {
        this.experienceJpaRepository = experienceJpaRepository;
    }

    @Override
    public Optional<Experience> findById(UUID id) {
        return experienceJpaRepository.findById(id).map(ExperienceEntity::toDomain);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return experienceJpaRepository.existsBySlug(slug);
    }

    @Override
    public boolean existsBySlugAndIdNot(String slug, UUID id) {
        return experienceJpaRepository.existsBySlugAndIdNot(slug, id);
    }

    @Override
    public Experience save(Experience experience) {
        return experienceJpaRepository.save(ExperienceEntity.fromDomain(experience)).toDomain();
    }

    @Override
    public void deleteById(UUID id) {
        experienceJpaRepository.deleteById(id);
    }
}
