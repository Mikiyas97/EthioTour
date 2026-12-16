package com.ethiotour.backend.repository.entity;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/**
 * Shared serialization helpers for storing small string and UUID lists in TEXT columns.
 */
final class EntityCodec {

    private static final String PIPE_SEPARATOR = "||";

    private EntityCodec() {
    }

    static String joinPipe(List<String> items) {
        if (items == null || items.isEmpty()) {
            return null;
        }
        return String.join(PIPE_SEPARATOR, items);
    }

    static List<String> splitPipe(String raw) {
        if (raw == null || raw.isBlank()) {
            return List.of();
        }
        return Arrays.stream(raw.split("\\|\\|"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    static String joinComma(List<String> items) {
        if (items == null || items.isEmpty()) {
            return null;
        }
        return String.join(",", items);
    }

    static List<String> splitComma(String raw) {
        if (raw == null || raw.isBlank()) {
            return List.of();
        }
        return Arrays.stream(raw.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    static String joinUuids(List<UUID> ids) {
        if (ids == null || ids.isEmpty()) {
            return null;
        }
        return String.join(",", ids.stream().map(UUID::toString).toList());
    }

    static List<UUID> splitUuids(String raw) {
        if (raw == null || raw.isBlank()) {
            return List.of();
        }
        return Arrays.stream(raw.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(UUID::fromString)
                .toList();
    }
}
