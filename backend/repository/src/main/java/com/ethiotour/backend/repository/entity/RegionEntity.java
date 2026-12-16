package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.model.Region;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "regions")
public class RegionEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(nullable = false, unique = true, length = 100)
    private String slug;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, length = 500)
    private String description;

    protected RegionEntity() {
    }

    public Region toDomain() {
        return new Region(id, slug, name, description);
    }
}
