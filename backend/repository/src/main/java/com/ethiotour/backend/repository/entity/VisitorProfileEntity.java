package com.ethiotour.backend.repository.entity;

import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.enums.TravelStyle;
import com.ethiotour.backend.domain.model.VisitorProfile;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/**
 * JPA entity mapping the {@code visitor_profiles} table.
 */
@Entity
@Table(name = "visitor_profiles")
public class VisitorProfileEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "user_id", nullable = false, unique = true, updatable = false)
    private UUID userId;

    @Column(name = "display_name", nullable = false, length = 150)
    private String displayName;

    @Column(length = 40)
    private String phone;

    @Column(length = 100)
    private String country;

    @Column(length = 500)
    private String bio;

    @Enumerated(EnumType.STRING)
    @Column(name = "preferred_currency", nullable = false, length = 10)
    private PreferredCurrency preferredCurrency;

    @Enumerated(EnumType.STRING)
    @Column(name = "travel_style", length = 32)
    private TravelStyle travelStyle;

    @Column(name = "travel_interests", columnDefinition = "TEXT")
    private String travelInterests;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected VisitorProfileEntity() {
    }

    public static VisitorProfileEntity fromDomain(VisitorProfile profile) {
        VisitorProfileEntity entity = new VisitorProfileEntity();
        entity.id = profile.getId();
        entity.userId = profile.getUserId();
        entity.displayName = profile.getDisplayName();
        entity.phone = profile.getPhone();
        entity.country = profile.getCountry();
        entity.bio = profile.getBio();
        entity.preferredCurrency = profile.getPreferredCurrency();
        entity.travelStyle = profile.getTravelStyle();
        entity.travelInterests = profile.getTravelInterests().isEmpty()
                ? null
                : String.join(",", profile.getTravelInterests());
        entity.updatedAt = profile.getUpdatedAt();
        return entity;
    }

    public VisitorProfile toDomain() {
        List<String> parsedInterests = (travelInterests == null || travelInterests.isBlank())
                ? List.of()
                : Arrays.asList(travelInterests.split(","));
        return new VisitorProfile(
                id,
                userId,
                displayName,
                phone,
                country,
                bio,
                preferredCurrency,
                travelStyle,
                parsedInterests,
                updatedAt
        );
    }
}
