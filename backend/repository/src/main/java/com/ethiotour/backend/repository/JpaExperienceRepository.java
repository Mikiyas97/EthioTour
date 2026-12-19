package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.ExperienceRepository;
import com.ethiotour.backend.domain.model.Experience;
import com.ethiotour.backend.repository.entity.ExperienceEntity;
import com.ethiotour.backend.repository.jpa.ExperienceJpaRepository;
import com.ethiotour.backend.repository.specification.CatalogSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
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
    public Page<Experience> findAll(
            String query,
            String category,
            String region,
            UUID destinationId,
            boolean publishedOnly,
            Pageable pageable
    ) {
        Specification<ExperienceEntity> spec = CatalogSpecifications.combineAnd(
                publishedOnly ? CatalogSpecifications.equalValue("published", true) : null,
                CatalogSpecifications.searchText(query, "name", "summary", "description", "region", "category"),
                CatalogSpecifications.equalIgnoreCase("category", category),
                CatalogSpecifications.equalIgnoreCase("region", region),
                CatalogSpecifications.equalValue("destinationId", destinationId)
        );
        return experienceJpaRepository.findAll(spec, pageable).map(ExperienceEntity::toDomain);
    }

    @Override
    public Optional<Experience> findById(UUID id) {
        return experienceJpaRepository.findById(id).map(ExperienceEntity::toDomain);
    }

    @Override
    public Optional<Experience> findBySlug(String slug) {
        return experienceJpaRepository.findBySlug(slug).map(ExperienceEntity::toDomain);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return experienceJpaRepository.existsBySlug(slug);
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
