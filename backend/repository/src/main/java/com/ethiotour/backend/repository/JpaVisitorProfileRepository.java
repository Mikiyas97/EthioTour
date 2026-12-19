package com.ethiotour.backend.repository;

import com.ethiotour.backend.service.repository.VisitorProfileRepository;
import com.ethiotour.backend.domain.model.VisitorProfile;
import com.ethiotour.backend.repository.entity.VisitorProfileEntity;
import com.ethiotour.backend.repository.jpa.VisitorProfileJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * JPA-backed implementation of {@link VisitorProfileRepository}.
 */
@Repository
public class JpaVisitorProfileRepository implements VisitorProfileRepository {

    private final VisitorProfileJpaRepository visitorProfileJpaRepository;

    public JpaVisitorProfileRepository(VisitorProfileJpaRepository visitorProfileJpaRepository) {
        this.visitorProfileJpaRepository = visitorProfileJpaRepository;
    }

    @Override
    public Optional<VisitorProfile> findByUserId(UUID userId) {
        return visitorProfileJpaRepository.findByUserId(userId).map(VisitorProfileEntity::toDomain);
    }

    @Override
    public VisitorProfile save(VisitorProfile profile) {
        return visitorProfileJpaRepository.save(VisitorProfileEntity.fromDomain(profile)).toDomain();
    }
}
