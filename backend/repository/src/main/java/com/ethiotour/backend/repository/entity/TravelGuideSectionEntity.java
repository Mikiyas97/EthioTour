package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.TravelGuideSection;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "travel_guide_sections")
public class TravelGuideSectionEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(nullable = false, unique = true, length = 100)
    private String slug;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 500)
    private String summary;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String points;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    protected TravelGuideSectionEntity() {
    }

    public TravelGuideSection toDomain() {
        return new TravelGuideSection(id, slug, title, summary, EntityCodec.splitPipe(points), sortOrder);
    }
}
