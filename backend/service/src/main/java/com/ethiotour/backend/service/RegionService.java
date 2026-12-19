package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.model.Region;
import com.ethiotour.backend.service.repository.RegionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Coordinates public Ethiopian region discovery endpoints.
 */
@Service
public class RegionService {

    private final RegionRepository regionRepository;

    public RegionService(RegionRepository regionRepository) {
        this.regionRepository = regionRepository;
    }

    @Transactional(readOnly = true)
    public List<Region> listRegions() {
        return regionRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Region getRegion(String idOrSlug) {
        return CatalogQuerySupport.resolveByIdOrSlug(
                idOrSlug,
                regionRepository::findById,
                regionRepository::findBySlug,
                "Region"
        );
    }
}
