package com.ethiotour.backend.repository.specification;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Reusable JPA {@link Specification} builders for public catalog filtering and text search.
 */
public final class CatalogSpecifications {

    private CatalogSpecifications() {
    }

    public static <T> Specification<T> searchText(String queryText, String... fields) {
        if (queryText == null || queryText.isBlank() || fields == null || fields.length == 0) {
            return null;
        }
        String pattern = "%" + escapeLike(queryText.trim().toLowerCase(Locale.ROOT)) + "%";
        return (root, query, cb) -> {
            Predicate[] predicates = new Predicate[fields.length];
            for (int i = 0; i < fields.length; i++) {
                predicates[i] = cb.like(cb.lower(root.get(fields[i])), pattern, '\\');
            }
            return cb.or(predicates);
        };
    }

    public static <T> Specification<T> equalIgnoreCase(String field, String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        String normalized = value.trim().toLowerCase(Locale.ROOT);
        return (root, query, cb) -> cb.equal(cb.lower(root.get(field)), normalized);
    }

    public static <T> Specification<T> equalValue(String field, Object value) {
        if (value == null) {
            return null;
        }
        return (root, query, cb) -> cb.equal(root.get(field), value);
    }

    @SafeVarargs
    public static <T> Specification<T> combineAnd(Specification<T>... specs) {
        List<Specification<T>> active = new ArrayList<>();
        if (specs != null) {
            for (Specification<T> spec : specs) {
                if (spec != null) {
                    active.add(spec);
                }
            }
        }
        return active.isEmpty() ? Specification.unrestricted() : Specification.allOf(active);
    }

    private static String escapeLike(String input) {
        return input
                .replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_");
    }
}
