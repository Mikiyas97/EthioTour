package com.ethiotour.backend.domain.model;

import java.util.UUID;

/**
 * Framework-agnostic Ethiopian tourism region domain model.
 */
public record Region(
        UUID id,
        String slug,
        String name,
        String description
) {
}
