package com.ethiotour.backend.service;

import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.domain.valueobject.CatalogSlug;

/**
 * Shared validation helpers for admin catalog CRUD services.
 */
final class AdminCatalogValidation {

    private AdminCatalogValidation() {
    }

    static String normalizeSlug(String rawSlug) {
        return CatalogSlug.normalizeAndValidate(rawSlug);
    }

    static void ensureSlugAvailable(boolean exists, String resourceLabel, String slug) {
        if (exists) {
            throw new DomainException(
                    DomainErrorCode.CONFLICT,
                    resourceLabel + " with slug '" + slug + "' already exists"
            );
        }
    }

    static void ensureCodeAvailable(boolean exists, String resourceLabel, String code) {
        if (exists) {
            throw new DomainException(
                    DomainErrorCode.CONFLICT,
                    resourceLabel + " with code '" + code + "' already exists"
            );
        }
    }

    static DomainException notFound(String resourceLabel, Object id) {
        return new DomainException(
                DomainErrorCode.NOT_FOUND,
                resourceLabel + " not found: " + id
        );
    }
}
