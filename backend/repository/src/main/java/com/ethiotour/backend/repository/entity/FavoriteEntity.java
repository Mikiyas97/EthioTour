package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.model.Favorite;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.time.Instant;
import java.util.UUID;

/**
 * JPA entity mapping the {@code favorites} table.
 */
@Entity
@Table(
        name = "favorites",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_favorites_visitor_content",
                        columnNames = {"visitor_id", "content_type", "content_id"}
                )
        }
)
public class FavoriteEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "visitor_id", nullable = false, updatable = false)
    private UUID visitorId;

    @Enumerated(EnumType.STRING)
    @Column(name = "content_type", nullable = false, updatable = false, length = 32)
    private ContentType contentType;

    @Column(name = "content_id", nullable = false, updatable = false)
    private UUID contentId;

    @Column(name = "metadata_snapshot", columnDefinition = "TEXT")
    private String metadataSnapshot;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected FavoriteEntity() {
    }

    public static FavoriteEntity fromDomain(Favorite favorite) {
        FavoriteEntity entity = new FavoriteEntity();
        entity.id = favorite.getId();
        entity.visitorId = favorite.getVisitorId();
        entity.contentType = favorite.getContentType();
        entity.contentId = favorite.getContentId();
        entity.metadataSnapshot = favorite.getMetadataSnapshot();
        entity.notes = favorite.getNotes();
        entity.createdAt = favorite.getCreatedAt();
        return entity;
    }

    public Favorite toDomain() {
        return new Favorite(
                id,
                visitorId,
                contentType,
                contentId,
                metadataSnapshot,
                notes,
                createdAt
        );
    }
}
