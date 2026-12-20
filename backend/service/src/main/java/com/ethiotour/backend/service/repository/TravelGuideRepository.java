package com.ethiotour.backend.service.repository;

import com.ethiotour.backend.domain.model.TravelGuideSection;

import java.util.List;

/**
 * Persistence boundary for reference Ethiopia travel guide sections.
 */
public interface TravelGuideRepository {

    List<TravelGuideSection> findAllOrdered();
}
