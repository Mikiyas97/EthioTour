package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.Destination;
import com.ethiotour.backend.repository.entity.DestinationEntity;
import com.ethiotour.backend.repository.jpa.DestinationJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link DestinationRepository}.
 */
@Repository
public class JpaDestinationRepository implements DestinationRepository {

    private final DestinationJpaRepository destinationJpaRepository;

    public JpaDestinationRepository(DestinationJpaRepository destinationJpaRepository) {
        this.destinationJpaRepository = destinationJpaRepository;
    }

    @Override
    public Optional<Destination> findById(UUID id) {
        return destinationJpaRepository.findById(id).map(DestinationEntity::toDomain);
    }

    @Override
    public boolean existsById(UUID id) {
        return destinationJpaRepository.existsById(id);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return destinationJpaRepository.existsBySlug(slug);
    }

    @Override
    public boolean existsBySlugAndIdNot(String slug, UUID id) {
        return destinationJpaRepository.existsBySlugAndIdNot(slug, id);
    }

    @Override
    public boolean existsByCodeIgnoreCase(String code) {
        return destinationJpaRepository.existsByCodeIgnoreCase(code);
    }

    @Override
    public boolean existsByCodeIgnoreCaseAndIdNot(String code, UUID id) {
        return destinationJpaRepository.existsByCodeIgnoreCaseAndIdNot(code, id);
    }

    @Override
    public Destination save(Destination destination) {
        return destinationJpaRepository.save(DestinationEntity.fromDomain(destination)).toDomain();
    }

    @Override
    public void deleteById(UUID id) {
        destinationJpaRepository.deleteById(id);
    }
}
