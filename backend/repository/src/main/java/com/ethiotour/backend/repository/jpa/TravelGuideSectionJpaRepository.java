package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.TravelGuideSectionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TravelGuideSectionJpaRepository extends JpaRepository<TravelGuideSectionEntity, UUID> {

    List<TravelGuideSectionEntity> findAllByOrderBySortOrderAsc();
}
