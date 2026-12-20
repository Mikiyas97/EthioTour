package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.Accommodation;
import com.ethiotour.backend.repository.entity.AccommodationEntity;
import com.ethiotour.backend.repository.jpa.AccommodationJpaRepository;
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
    public Optional<Accommodation> findById(UUID id) {
        return accommodationJpaRepository.findById(id).map(AccommodationEntity::toDomain);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return accommodationJpaRepository.existsBySlug(slug);
    }

    @Override
    public boolean existsBySlugAndIdNot(String slug, UUID id) {
        return accommodationJpaRepository.existsBySlugAndIdNot(slug, id);
    }

    @Override
    public Accommodation save(Accommodation accommodation) {
        return accommodationJpaRepository.save(AccommodationEntity.fromDomain(accommodation)).toDomain();
    }

    @Override
    public void deleteById(UUID id) {
        accommodationJpaRepository.deleteById(id);
    }
}
