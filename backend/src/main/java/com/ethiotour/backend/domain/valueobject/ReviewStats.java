package com.ethiotour.backend.domain.valueobject;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Aggregated rating statistics computed strictly from approved reviews.
 */
public record ReviewStats(
        long totalReviews,
        double averageRating,
        Map<Integer, Long> ratingCounts
) {

    public ReviewStats {
        Map<Integer, Long> normalized = new LinkedHashMap<>();
        for (int rating = 1; rating <= 5; rating++) {
            long count = ratingCounts != null ? Math.max(0L, ratingCounts.getOrDefault(rating, 0L)) : 0L;
            normalized.put(rating, count);
        }
        ratingCounts = Collections.unmodifiableMap(normalized);
    }

    public static ReviewStats fromRatingCounts(Map<Integer, Long> rawCounts) {
        Map<Integer, Long> normalized = new LinkedHashMap<>();
        long total = 0L;
        long weightedSum = 0L;
        for (int rating = 1; rating <= 5; rating++) {
            long count = rawCounts != null ? Math.max(0L, rawCounts.getOrDefault(rating, 0L)) : 0L;
            normalized.put(rating, count);
            total += count;
            weightedSum += rating * count;
        }
        double average = total == 0L
                ? 0.0
                : BigDecimal.valueOf(weightedSum)
                        .divide(BigDecimal.valueOf(total), 2, RoundingMode.HALF_UP)
                        .doubleValue();
        return new ReviewStats(total, average, normalized);
    }
}
