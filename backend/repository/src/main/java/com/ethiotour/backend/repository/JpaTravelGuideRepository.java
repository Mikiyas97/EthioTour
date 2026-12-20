package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.TravelGuideSection;
import com.ethiotour.backend.repository.entity.TravelGuideSectionEntity;
import com.ethiotour.backend.repository.jpa.TravelGuideSectionJpaRepository;
import com.ethiotour.backend.service.repository.TravelGuideRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JpaTravelGuideRepository implements TravelGuideRepository {

    private final TravelGuideSectionJpaRepository travelGuideSectionJpaRepository;

    public JpaTravelGuideRepository(TravelGuideSectionJpaRepository travelGuideSectionJpaRepository) {
        this.travelGuideSectionJpaRepository = travelGuideSectionJpaRepository;
    }

    @Override
    public List<TravelGuideSection> findAllOrdered() {
        return travelGuideSectionJpaRepository.findAllByOrderBySortOrderAsc().stream()
                .map(TravelGuideSectionEntity::toDomain)
                .toList();
    }
}
