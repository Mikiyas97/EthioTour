package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.dto.request.LoginRequest;
import com.ethiotour.backend.dto.request.RegisterRequest;
import com.ethiotour.backend.dto.response.ApiResponse;
import com.ethiotour.backend.dto.response.AuthTokenResponse;
import com.ethiotour.backend.dto.response.UserSummaryResponse;
import com.ethiotour.backend.service.AuthService;
import com.ethiotour.backend.service.AuthService.AuthSession;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
        User created = authService.registerVisitor(request.fullName(), request.email(), request.password());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Visitor registered successfully", UserSummaryResponse.fromDomain(created)));
    }

    @PostMapping("/login")
    @Operation(summary = "Authenticate visitor or administrator", description = "Verifies credentials and issues JWT access and refresh tokens for active accounts.")
    public ResponseEntity<ApiResponse<AuthTokenResponse>> login(@Valid @RequestBody LoginRequest request) {
        AuthSession session = authService.login(request.email(), request.password());
        AuthTokenResponse response = AuthTokenResponse.bearer(
                session.accessToken(),
                session.refreshToken(),
                session.expiresInSeconds(),
                UserSummaryResponse.fromDomain(session.user())
        );
        return ResponseEntity.ok(ApiResponse.ok("Login successful", response));
    }
}
