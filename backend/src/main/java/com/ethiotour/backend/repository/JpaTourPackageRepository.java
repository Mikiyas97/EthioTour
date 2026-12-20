package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.TourPackage;
import com.ethiotour.backend.repository.entity.TourPackageEntity;
import com.ethiotour.backend.repository.jpa.TourPackageJpaRepository;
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
    public Optional<TourPackage> findById(UUID id) {
        return tourPackageJpaRepository.findById(id).map(TourPackageEntity::toDomain);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return tourPackageJpaRepository.existsBySlug(slug);
    }

    @Override
    public boolean existsBySlugAndIdNot(String slug, UUID id) {
        return tourPackageJpaRepository.existsBySlugAndIdNot(slug, id);
    }

    @Override
    public TourPackage save(TourPackage tourPackage) {
        return tourPackageJpaRepository.save(TourPackageEntity.fromDomain(tourPackage)).toDomain();
    }

    @Override
    public void deleteById(UUID id) {
        tourPackageJpaRepository.deleteById(id);
    }
}
