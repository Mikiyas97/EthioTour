package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.domain.valueobject.ReviewStats;

import java.util.Map;

/**
 * Public rating statistics computed strictly from approved reviews.
 */
public record ReviewStatsResponse(
        long totalReviews,
        double averageRating,
        Map<Integer, Long> ratingCounts
) {

    public static ReviewStatsResponse fromValueObject(ReviewStats stats) {
        return new ReviewStatsResponse(
                stats.totalReviews(),
                stats.averageRating(),
                stats.ratingCounts()
        );
    }
}
