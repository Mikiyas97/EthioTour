package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.dto.request.ChangePasswordRequest;
import com.ethiotour.backend.dto.request.LoginRequest;
import com.ethiotour.backend.dto.request.RefreshTokenRequest;
import com.ethiotour.backend.dto.request.RegisterRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.AuthTokenResponse;
import com.ethiotour.backend.dto.response.UserSummaryResponse;
import com.ethiotour.backend.security.AuthenticatedUser;
import com.ethiotour.backend.service.AuthService;
import com.ethiotour.backend.service.AuthService.AuthSession;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Authentication endpoints for visitor registration and token lifecycle.
 */
@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentication", description = "Visitor registration, login, token refresh, and current session")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @Operation(summary = "Register a new visitor account", description = "Creates an active VISITOR account. Any client-supplied role is ignored.")
    public ResponseEntity<ApiResponse<UserSummaryResponse>> register(@Valid @RequestBody RegisterRequest request) {
        User created = authService.registerVisitor(
                request.fullName(),
                request.email(),
                request.password(),
                request.phone(),
                request.country()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Visitor registered successfully", UserSummaryResponse.fromDomain(created)));
    }

    @PostMapping("/login")
    @Operation(summary = "Authenticate visitor or administrator", description = "Verifies credentials and issues JWT access and refresh tokens for active accounts.")
    public ResponseEntity<ApiResponse<AuthTokenResponse>> login(@Valid @RequestBody LoginRequest request) {
        AuthSession session = authService.login(request.email(), request.password());
        return ResponseEntity.ok(ApiResponse.ok("Login successful", toTokenResponse(session)));
    }

    @PostMapping("/refresh")
    @Operation(summary = "Rotate refresh token", description = "Validates an active refresh token, revokes it, and issues a fresh access and refresh token pair.")
    public ResponseEntity<ApiResponse<AuthTokenResponse>> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        AuthSession session = authService.refreshSession(request.refreshToken());
        return ResponseEntity.ok(ApiResponse.ok("Token refreshed", toTokenResponse(session)));
    }

    @PostMapping("/logout")
    @Operation(summary = "Logout and revoke refresh token", description = "Revokes the supplied refresh token so it cannot be reused.")
    public ResponseEntity<ApiResponse<Void>> logout(@Valid @RequestBody RefreshTokenRequest request) {
        authService.logout(request.refreshToken());
        return ResponseEntity.ok(ApiResponse.ok("Logged out successfully", null));
    }

    @GetMapping("/me")
    @Operation(
            summary = "Get current authenticated user",
            description = "Returns non-sensitive identity, role, and account status for the caller's Bearer token.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<ApiResponse<UserSummaryResponse>> me(@AuthenticationPrincipal AuthenticatedUser principal) {
        User currentUser = authService.getCurrentUser(principal.getId());
        return ResponseEntity.ok(ApiResponse.ok(UserSummaryResponse.fromDomain(currentUser)));
    }

    @PostMapping("/change-password")
    @Operation(
            summary = "Change current user's password",
            description = "Verifies current password, updates password hash, and revokes existing refresh tokens.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<ApiResponse<Void>> changePassword(
            @AuthenticationPrincipal AuthenticatedUser principal,
            @Valid @RequestBody ChangePasswordRequest request
    ) {
        authService.changePassword(principal.getId(), request.currentPassword(), request.newPassword());
        return ResponseEntity.ok(ApiResponse.ok("Password updated successfully", null));
    }

    private AuthTokenResponse toTokenResponse(AuthSession session) {
        return AuthTokenResponse.bearer(
                session.accessToken(),
                session.refreshToken(),
                session.expiresInSeconds(),
                UserSummaryResponse.fromDomain(session.user())
        );
    }
}
