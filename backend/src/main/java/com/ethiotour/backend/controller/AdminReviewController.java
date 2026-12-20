package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.ModerationStatus;
import com.ethiotour.backend.dto.request.ModerateReviewRequest;
import com.ethiotour.backend.dto.response.AdminReviewResponse;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.security.AuthenticatedUser;
import com.ethiotour.backend.service.AdminReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Administrator endpoints for listing and moderating visitor reviews.
 */
@RestController
@RequestMapping("/api/v1/admin/reviews")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Reviews", description = "Administrator review listing and moderation endpoints")
@SecurityRequirement(name = "bearerAuth")
public class AdminReviewController {

    private final AdminReviewService adminReviewService;

    public AdminReviewController(AdminReviewService adminReviewService) {
        this.adminReviewService = adminReviewService;
    }

    @GetMapping
    @Operation(summary = "List reviews for moderation", description = "Returns a paginated list of reviews, optionally filtered by moderationStatus. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<PagedResponse<AdminReviewResponse>>> listReviews(
            @RequestParam(required = false) ModerationStatus moderationStatus,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        var result = adminReviewService.listReviews(moderationStatus, page, size);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(result, AdminReviewResponse::fromDomain)));
    }

    @PatchMapping("/{id}/moderate")
    @Operation(summary = "Moderate a review", description = "Approves or rejects a review and records the authenticated administrator's ID and timestamp. Requires ADMIN role.")
    public ResponseEntity<ApiResponse<AdminReviewResponse>> moderateReview(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID id,
            @Valid @RequestBody ModerateReviewRequest request
    ) {
        var moderated = adminReviewService.moderateReview(
                id,
                principal.getId(),
                request.moderationStatus()
        );
        return ResponseEntity.ok(ApiResponse.ok("Review moderated", AdminReviewResponse.fromDomain(moderated)));
    }
}
