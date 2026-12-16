package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.model.TravelGuideSection;

import java.util.List;
import java.util.UUID;

public record TravelGuideSectionResponse(
        UUID id,
        String slug,
        String title,
        String summary,
        List<String> points,
        int sortOrder
) {
    public static TravelGuideSectionResponse fromDomain(TravelGuideSection section) {
        return new TravelGuideSectionResponse(
                section.id(),
                section.slug(),
                section.title(),
                section.summary(),
                section.points(),
                section.sortOrder()
        );
    }
}
