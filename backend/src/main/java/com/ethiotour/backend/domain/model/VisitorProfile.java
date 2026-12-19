package com.ethiotour.backend.domain.model;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.enums.PreferredCurrency;
import com.ethiotour.backend.domain.enums.TravelStyle;
import com.ethiotour.backend.domain.exception.DomainException;

import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * Framework-agnostic visitor profile and travel preferences domain entity.
 */
public class VisitorProfile {

    public static final int MAX_INTERESTS = 15;
    public static final int MAX_INTEREST_LENGTH = 40;

    private final UUID id;
    private final UUID userId;
    private String displayName;
    private String phone;
    private String country;
    private String bio;
    private PreferredCurrency preferredCurrency;
    private TravelStyle travelStyle;
    private List<String> travelInterests;
    private Instant updatedAt;

    public VisitorProfile(
            UUID id,
            UUID userId,
            String displayName,
            String phone,
            String country,
            String bio,
            PreferredCurrency preferredCurrency,
            TravelStyle travelStyle,
            List<String> travelInterests,
            Instant updatedAt
    ) {
        this.id = id != null ? id : UUID.randomUUID();
        if (userId == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "User ID must not be null");
        }
        this.userId = userId;
        this.displayName = normalizeRequiredText(displayName, "Display name");
        this.phone = normalizeOptionalText(phone);
        this.country = normalizeOptionalText(country);
        this.bio = normalizeOptionalText(bio);
        this.preferredCurrency = preferredCurrency != null ? preferredCurrency : PreferredCurrency.USD;
        this.travelStyle = travelStyle;
        this.travelInterests = sanitizeInterests(travelInterests);
        this.updatedAt = updatedAt != null ? updatedAt : Instant.now();
    }

    public static VisitorProfile createDefault(User user) {
        return new VisitorProfile(
                UUID.randomUUID(),
                user.getId(),
                user.getFullName(),
                null,
                null,
                null,
                PreferredCurrency.USD,
                null,
                List.of(),
                Instant.now()
        );
    }

    public void updateDetails(String displayName, String phone, String country, String bio) {
        this.displayName = normalizeRequiredText(displayName, "Display name");
        this.phone = normalizeOptionalText(phone);
        this.country = normalizeOptionalText(country);
        this.bio = normalizeOptionalText(bio);
        this.updatedAt = Instant.now();
    }

    public void updatePreferences(
            PreferredCurrency preferredCurrency,
            TravelStyle travelStyle,
            List<String> travelInterests
    ) {
        if (preferredCurrency == null) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Preferred currency is required");
        }
        this.preferredCurrency = preferredCurrency;
        this.travelStyle = travelStyle;
        this.travelInterests = sanitizeInterests(travelInterests);
        this.updatedAt = Instant.now();
    }

    private static String normalizeRequiredText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " must not be blank");
        }
        return value.trim();
    }

    private static String normalizeOptionalText(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    private static List<String> sanitizeInterests(List<String> raw) {
        if (raw == null || raw.isEmpty()) {
            return List.of();
        }
        if (raw.size() > MAX_INTERESTS) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "At most " + MAX_INTERESTS + " travel interests are allowed"
            );
        }
        Set<String> deduplicated = new LinkedHashSet<>();
        for (String tag : raw) {
            if (tag == null || tag.isBlank()) {
                throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Travel interest tags must not be blank");
            }
            String trimmed = tag.trim();
            if (trimmed.length() > MAX_INTEREST_LENGTH || trimmed.contains(",")) {
                throw new DomainException(
                        DomainErrorCode.VALIDATION_ERROR,
                        "Each travel interest must be 1-" + MAX_INTEREST_LENGTH + " characters without commas"
                );
            }
            deduplicated.add(trimmed);
        }
        return List.copyOf(new ArrayList<>(deduplicated));
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getPhone() {
        return phone;
    }

    public String getCountry() {
        return country;
    }

    public String getBio() {
        return bio;
    }

    public PreferredCurrency getPreferredCurrency() {
        return preferredCurrency;
    }

    public TravelStyle getTravelStyle() {
        return travelStyle;
    }

    public List<String> getTravelInterests() {
        return travelInterests;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
