package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.enums.DomainErrorCode;
import com.ethiotour.backend.domain.exception.DomainException;
import com.ethiotour.backend.dto.request.UpdateAccountStatusRequest;
import com.ethiotour.backend.dto.request.UpdatePreferencesRequest;
import com.ethiotour.backend.dto.request.UpdateProfileRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.UserSummaryResponse;
import com.ethiotour.backend.dto.response.VisitorProfileResponse;
import com.ethiotour.backend.security.AuthenticatedUser;
import com.ethiotour.backend.service.UserAccountService;
import com.ethiotour.backend.service.VisitorProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoints for managing the authenticated visitor's personal profile.
 */
@RestController
@RequestMapping("/api/v1/profile")
@Tag(name = "Visitor Profile", description = "Retrieve and update authenticated visitor profile details")
@SecurityRequirement(name = "bearerAuth")
public class VisitorProfileController {

    private final VisitorProfileService visitorProfileService;
    private final UserAccountService userAccountService;

    public VisitorProfileController(
            VisitorProfileService visitorProfileService,
            UserAccountService userAccountService
    ) {
        this.visitorProfileService = visitorProfileService;
        this.userAccountService = userAccountService;
    }

    @GetMapping
    @Operation(summary = "Get visitor profile", description = "Returns the authenticated user's profile, initializing defaults if absent.")
    public ResponseEntity<ApiResponse<VisitorProfileResponse>> getProfile(
            @AuthenticationPrincipal AuthenticatedUser principal
    ) {
        var view = visitorProfileService.getProfile(principal.getId());
        return ResponseEntity.ok(ApiResponse.ok(VisitorProfileResponse.fromView(view)));
    }

    @PutMapping
    @Operation(summary = "Update visitor profile", description = "Updates display name, phone, country, and bio for the authenticated user.")
    public ResponseEntity<ApiResponse<VisitorProfileResponse>> updateProfile(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @Valid @RequestBody UpdateProfileRequest request
    ) {
        var view = visitorProfileService.updateProfile(
                principal.getId(),
                request.displayName(),
                request.phone(),
                request.country(),
                request.bio()
        );
        return ResponseEntity.ok(ApiResponse.ok("Profile updated", VisitorProfileResponse.fromView(view)));
    }

    @PatchMapping("/preferences")
    @Operation(summary = "Update travel preferences", description = "Updates preferred currency (USD/ETB), travel style, and travel interests.")
    public ResponseEntity<ApiResponse<VisitorProfileResponse>> updatePreferences(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @Valid @RequestBody UpdatePreferencesRequest request
    ) {
        var view = visitorProfileService.updatePreferences(
                principal.getId(),
                request.preferredCurrency(),
                request.travelStyle(),
                request.travelInterests()
        );
        return ResponseEntity.ok(ApiResponse.ok("Preferences updated", VisitorProfileResponse.fromView(view)));
    }

    @PatchMapping("/status")
    @Operation(summary = "Deactivate own account", description = "Deactivates the authenticated visitor's account and revokes all active refresh tokens.")
    public ResponseEntity<ApiResponse<UserSummaryResponse>> updateStatus(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @Valid @RequestBody UpdateAccountStatusRequest request
    ) {
        if (request.status() != AccountStatus.DEACTIVATED) {
            throw new DomainException(
                    DomainErrorCode.BUSINESS_RULE_VIOLATION,
                    "Self-service status update only supports account deactivation"
            );
        }
        var updated = userAccountService.deactivateAccount(principal.getId(), principal.getId());
        return ResponseEntity.ok(ApiResponse.ok("Account deactivated", UserSummaryResponse.fromDomain(updated)));
    }
}
