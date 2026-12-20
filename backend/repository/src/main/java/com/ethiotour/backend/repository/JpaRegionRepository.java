package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.Region;
import com.ethiotour.backend.repository.entity.RegionEntity;
import com.ethiotour.backend.repository.jpa.RegionJpaRepository;
import com.ethiotour.backend.service.repository.RegionRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaRegionRepository implements RegionRepository {

    private final RegionJpaRepository regionJpaRepository;

    public JpaRegionRepository(RegionJpaRepository regionJpaRepository) {
        this.regionJpaRepository = regionJpaRepository;
    }

    @Override
    public List<Region> findAll() {
        return regionJpaRepository.findAllByOrderByNameAsc().stream()
                .map(RegionEntity::toDomain)
                .toList();
    }

    @Override
    public Optional<Region> findById(UUID id) {
        return regionJpaRepository.findById(id).map(RegionEntity::toDomain);
    }

    @Override
    public Optional<Region> findBySlug(String slug) {
        return regionJpaRepository.findBySlug(slug).map(RegionEntity::toDomain);
    }
}
