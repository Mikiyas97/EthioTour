package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.domain.model.Review;
import com.ethiotour.backend.dto.request.SaveReviewRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.ItemReviewsResponse;
import com.ethiotour.backend.dto.response.ReviewResponse;
import com.ethiotour.backend.security.AuthenticatedUser;
import com.ethiotour.backend.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Public read and authenticated visitor endpoints for catalog item reviews and ratings.
 */
@RestController
@RequestMapping("/api/v1/reviews")
@Tag(name = "Reviews", description = "Public review listings and authenticated review submissions")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping
    @Operation(summary = "List published reviews for a catalog item")
    public ResponseEntity<ApiResponse<ItemReviewsResponse>> listForItem(
            @RequestParam ContentType contentType,
            @RequestParam UUID contentId
    ) {
        return ResponseEntity.ok(ApiResponse.ok(ItemReviewsResponse.fromView(reviewService.listForItem(contentType, contentId))));
    }

    @PostMapping
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Submit or update a review")
    public ResponseEntity<ApiResponse<ReviewResponse>> submitReview(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @Valid @RequestBody SaveReviewRequest req
    ) {
        Review saved = reviewService.submitReview(
                principal.getId(),
                req.contentType(),
                req.contentId(),
                req.rating(),
                req.comment()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Review submitted", ReviewResponse.fromDomain(saved)));
    }

    @DeleteMapping("/{id}")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Delete own review")
    public ResponseEntity<ApiResponse<Void>> deleteReview(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID id
    ) {
        boolean isAdmin = principal.getRole() == Role.ADMIN;
        reviewService.deleteReview(principal.getId(), isAdmin, id);
        return ResponseEntity.ok(ApiResponse.ok("Review deleted", null));
    }
}
