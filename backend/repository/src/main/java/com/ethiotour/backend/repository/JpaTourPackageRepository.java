package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.TourPackageRepository;
import com.ethiotour.backend.domain.model.TourPackage;
import com.ethiotour.backend.repository.entity.TourPackageEntity;
import com.ethiotour.backend.repository.jpa.TourPackageJpaRepository;
import com.ethiotour.backend.repository.specification.CatalogSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link TourPackageRepository}.
 */
@Repository
public class JpaTourPackageRepository implements TourPackageRepository {

    private final TourPackageJpaRepository tourPackageJpaRepository;

    public JpaTourPackageRepository(TourPackageJpaRepository tourPackageJpaRepository) {
        this.tourPackageJpaRepository = tourPackageJpaRepository;
    }

    @Override
    public Page<TourPackage> findAll(
            String query,
            Integer durationDays,
            String category,
            String region,
            boolean publishedOnly,
            Pageable pageable
    ) {
        Specification<TourPackageEntity> spec = CatalogSpecifications.combineAnd(
                publishedOnly ? CatalogSpecifications.equalValue("published", true) : null,
                CatalogSpecifications.searchText(query, "name", "summary", "description", "highlights", "region", "category"),
                CatalogSpecifications.equalValue("durationDays", durationDays),
                CatalogSpecifications.equalIgnoreCase("category", category),
                CatalogSpecifications.equalIgnoreCase("region", region)
        );
        return tourPackageJpaRepository.findAll(spec, pageable).map(TourPackageEntity::toDomain);
    }

    @Override
    public Optional<TourPackage> findById(UUID id) {
        return tourPackageJpaRepository.findById(id).map(TourPackageEntity::toDomain);
    }

    @Override
    public Optional<TourPackage> findBySlug(String slug) {
        return tourPackageJpaRepository.findBySlug(slug).map(TourPackageEntity::toDomain);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return tourPackageJpaRepository.existsBySlug(slug);
    }

    @Override
    public TourPackage save(TourPackage tourPackage) {
        return tourPackageJpaRepository.save(TourPackageEntity.fromDomain(tourPackage)).toDomain();
    }

    @Override
    public void deleteById(UUID id) {
        tourPackageJpaRepository.deleteById(id);
    }

    @Override
    public long countPublished() {
        return tourPackageJpaRepository.countByPublishedTrue();
    }
}
