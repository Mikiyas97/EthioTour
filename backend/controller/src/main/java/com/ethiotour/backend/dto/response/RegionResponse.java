package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.Region;

import java.util.UUID;

public record RegionResponse(UUID id, String slug, String name, String description) {
    public static RegionResponse fromDomain(Region region) {
        return new RegionResponse(region.id(), region.slug(), region.name(), region.description());
    }
}
