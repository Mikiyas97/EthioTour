package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.RegionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RegionJpaRepository extends JpaRepository<RegionEntity, UUID> {

    List<RegionEntity> findAllByOrderByNameAsc();

    Optional<RegionEntity> findBySlug(String slug);
}
