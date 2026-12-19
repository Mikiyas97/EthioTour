package com.ethiotour.backend.controller;

import com.ethiotour.backend.dto.request.CreateFavoriteRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.FavoriteResponse;
import com.ethiotour.backend.dto.response.PagedResponse;
import com.ethiotour.backend.security.AuthenticatedUser;
import com.ethiotour.backend.service.FavoriteService;
import com.ethiotour.backend.service.FavoriteService.FavoriteView;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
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
 * Authenticated visitor endpoints for managing saved favorite destinations and experiences.
 */
@RestController
@RequestMapping("/api/v1/favorites")
@Tag(name = "Favorites", description = "Save, list, and remove authenticated visitor favorites")
@SecurityRequirement(name = "bearerAuth")
public class FavoriteController {

    private final FavoriteService favoriteService;

    public FavoriteController(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }

    @PostMapping
    @Operation(
            summary = "Add item to favorites",
            description = "Saves a destination or experience to the authenticated visitor's favorites."
    )
    public ResponseEntity<ApiResponse<FavoriteResponse>> addFavorite(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @Valid @RequestBody CreateFavoriteRequest request
    ) {
        FavoriteView created = favoriteService.addFavorite(
                principal.getId(),
                request.contentType(),
                request.contentId(),
                request.metadataSnapshot(),
                request.notes()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Favorite added", FavoriteResponse.fromView(created)));
    }

    @GetMapping
    @Operation(
            summary = "List visitor favorites",
            description = "Returns a paginated list of the authenticated visitor's saved favorites with batch-loaded catalog summaries."
    )
    public ResponseEntity<ApiResponse<PagedResponse<FavoriteResponse>>> listFavorites(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @Parameter(description = "Zero-based page index")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size (1-100)")
            @RequestParam(defaultValue = "20") int size
    ) {
        Page<FavoriteView> favorites = favoriteService.listFavorites(principal.getId(), page, size);
        return ResponseEntity.ok(ApiResponse.ok(PagedResponse.from(favorites, FavoriteResponse::fromView)));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Remove a favorite",
            description = "Deletes a saved favorite belonging to the authenticated visitor."
    )
    public ResponseEntity<ApiResponse<Void>> removeFavorite(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @PathVariable UUID id
    ) {
        favoriteService.removeFavorite(principal.getId(), id);
        return ResponseEntity.ok(ApiResponse.ok("Favorite removed", null));
    }
}
