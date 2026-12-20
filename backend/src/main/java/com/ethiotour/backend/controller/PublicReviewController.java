package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.dto.response.PublicReviewResponse;
import com.ethiotour.backend.dto.response.ReviewStatsResponse;
import com.ethiotour.backend.service.PublicReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Public read-only endpoints for approved reviews and rating statistics.
 */
@RestController
@RequestMapping("/api/v1/reviews")
@Tag(name = "Public Reviews", description = "Publicly accessible approved reviews and rating statistics")
public class PublicReviewController {

    private final PublicReviewService publicReviewService;

    public PublicReviewController(PublicReviewService publicReviewService) {
        this.publicReviewService = publicReviewService;
    }

    @GetMapping
    @Operation(summary = "List approved reviews", description = "Returns a paginated list of APPROVED reviews, optionally filtered by contentType and contentId.")
    public ResponseEntity<ApiResponse<PagedResponse<PublicReviewResponse>>> listApprovedReviews(
            @RequestParam(required = false) ContentType contentType,
            @RequestParam(required = false) UUID contentId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        var result = publicReviewService.getApprovedReviews(contentType, contentId, page, size);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(result, PublicReviewResponse::fromDomain)));
    }

    @GetMapping("/stats")
    @Operation(summary = "Get approved review statistics", description = "Returns average rating, total approved count, and per-rating counts (1-5) for APPROVED reviews.")
    public ResponseEntity<ApiResponse<ReviewStatsResponse>> getApprovedStats(
            @RequestParam(required = false) ContentType contentType,
            @RequestParam(required = false) UUID contentId
    ) {
        var stats = publicReviewService.getApprovedStats(contentType, contentId);
        return ResponseEntity.ok(ApiResponse.ok(ReviewStatsResponse.fromValueObject(stats)));
    }
}
