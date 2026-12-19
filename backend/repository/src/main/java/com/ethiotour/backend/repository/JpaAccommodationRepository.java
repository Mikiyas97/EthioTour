package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.AccommodationRepository;
import com.ethiotour.backend.domain.model.Accommodation;
import com.ethiotour.backend.repository.entity.AccommodationEntity;
import com.ethiotour.backend.repository.jpa.AccommodationJpaRepository;
import com.ethiotour.backend.repository.specification.CatalogSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link AccommodationRepository}.
 */
@Repository
public class JpaAccommodationRepository implements AccommodationRepository {

    private final AccommodationJpaRepository accommodationJpaRepository;

    public JpaAccommodationRepository(AccommodationJpaRepository accommodationJpaRepository) {
        this.accommodationJpaRepository = accommodationJpaRepository;
    }

    @Override
    public Page<Accommodation> findAll(
            String query,
            String region,
            String accommodationType,
            String priceTier,
            boolean publishedOnly,
            Pageable pageable
    ) {
        Specification<AccommodationEntity> spec = CatalogSpecifications.combineAnd(
                publishedOnly ? CatalogSpecifications.equalValue("published", true) : null,
                CatalogSpecifications.searchText(
                        query,
                        "name",
                        "summary",
                        "description",
                        "region",
                        "category",
                        "accommodationType",
                        "priceTier"
                ),
                CatalogSpecifications.equalIgnoreCase("region", region),
                CatalogSpecifications.equalIgnoreCase("accommodationType", accommodationType),
                CatalogSpecifications.equalIgnoreCase("priceTier", priceTier)
        );
        return accommodationJpaRepository.findAll(spec, pageable).map(AccommodationEntity::toDomain);
    }

    @Override
    public Optional<Accommodation> findById(UUID id) {
        return accommodationJpaRepository.findById(id).map(AccommodationEntity::toDomain);
    }

    @Override
    public Optional<Accommodation> findBySlug(String slug) {
        return accommodationJpaRepository.findBySlug(slug).map(AccommodationEntity::toDomain);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return accommodationJpaRepository.existsBySlug(slug);
    }

    @Override
    public Accommodation save(Accommodation accommodation) {
        return accommodationJpaRepository.save(AccommodationEntity.fromDomain(accommodation)).toDomain();
    }

    @Override
    public void deleteById(UUID id) {
        accommodationJpaRepository.deleteById(id);
    }

    @Override
    public long countAll() {
        return accommodationJpaRepository.count();
    }
}
