package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.Review;
import com.ethiotour.backend.dto.request.PublishStatusRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.dto.response.ReviewResponse;
import com.ethiotour.backend.security.AuthenticatedUser;
import com.ethiotour.backend.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Administrator moderation endpoints for traveler reviews.
 */
@RestController
@RequestMapping("/api/v1/admin/reviews")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Reviews", description = "Administrator review moderation endpoints")
@SecurityRequirement(name = "bearerAuth")
public class AdminReviewController {

    private final ReviewService reviewService;

    public AdminReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping
    @Operation(summary = "List all reviews (admin)")
    public ResponseEntity<ApiResponse<PagedResponse<ReviewResponse>>> listAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        Page<Review> reviews = reviewService.listAll(page, size);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(reviews, ReviewResponse::fromDomain)));
    }

    @PatchMapping("/{id}/publish")
    @Operation(summary = "Publish or hide a review")
    public ResponseEntity<ApiResponse<ReviewResponse>> publish(
            @PathVariable UUID id,
            @RequestBody PublishStatusRequest req
    ) {
        Review updated = reviewService.updatePublishStatus(id, req.published());
        return ResponseEntity.ok(ApiResponse.ok("Review visibility updated", ReviewResponse.fromDomain(updated)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a review")
    public ResponseEntity<ApiResponse<Void>> delete(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID id
    ) {
        reviewService.deleteReview(principal.getId(), true, id);
        return ResponseEntity.ok(ApiResponse.ok("Review deleted", null));
    }
}
