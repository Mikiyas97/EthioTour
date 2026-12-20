package com.ethiotour.backend.domain.valueobject;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;

import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Reusable slug validation and normalization utility for tourism catalog resources.
 */
public final class CatalogSlug {

    public static final int MAX_LENGTH = 150;
    public static final String SLUG_REGEX = "^[a-z0-9]+(?:-[a-z0-9]+)*$";
    private static final Pattern SLUG_PATTERN = Pattern.compile(SLUG_REGEX);

    private CatalogSlug() {
    }

    /**
     * Trims, lowercases, and validates a catalog slug against the canonical URL-safe format.
     */
    public static String normalizeAndValidate(String rawSlug) {
        if (rawSlug == null || rawSlug.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, "Slug must not be blank");
        }
        String normalized = rawSlug.trim().toLowerCase(Locale.ROOT);
        if (normalized.length() > MAX_LENGTH) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Slug must not exceed " + MAX_LENGTH + " characters"
            );
        }
        if (!SLUG_PATTERN.matcher(normalized).matches()) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    "Slug must contain only lowercase letters, numbers, and single hyphens"
            );
        }
        return normalized;
    }

    public static String normalizeRequiredText(String value, String fieldName, int maxLength) {
        if (value == null || value.isBlank()) {
            throw new DomainException(DomainErrorCode.VALIDATION_ERROR, fieldName + " must not be blank");
        }
        String trimmed = value.trim();
        if (maxLength > 0 && trimmed.length() > maxLength) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    fieldName + " must not exceed " + maxLength + " characters"
            );
        }
        return trimmed;
    }

    public static String normalizeOptionalText(String value, String fieldName, int maxLength) {
        if (value == null || value.isBlank()) {
            return null;
        }
        String trimmed = value.trim();
        if (maxLength > 0 && trimmed.length() > maxLength) {
            throw new DomainException(
                    DomainErrorCode.VALIDATION_ERROR,
                    fieldName + " must not exceed " + maxLength + " characters"
            );
        }
        return trimmed;
    }
}
