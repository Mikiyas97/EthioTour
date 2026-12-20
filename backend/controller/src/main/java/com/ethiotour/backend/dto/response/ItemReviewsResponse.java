package com.ethiotour.backend.dto.response;

import com.ethiotour.backend.service.ReviewService.ItemReviewsView;

import java.util.List;

public record ItemReviewsResponse(
        double averageRating,
        long reviewCount,
        List<ReviewResponse> reviews
) {

    public static ItemReviewsResponse fromView(ItemReviewsView view) {
        return new ItemReviewsResponse(
                view.averageRating(),
                view.reviewCount(),
                view.reviews().stream().map(ReviewResponse::fromDomain).toList()
        );
    }
}
