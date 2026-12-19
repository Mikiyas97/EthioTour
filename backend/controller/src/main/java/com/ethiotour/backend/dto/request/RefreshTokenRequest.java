package com.ethiotour.backend.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * Request payload containing an opaque refresh token for rotation or logout revocation.
 */
public record RefreshTokenRequest(
        @NotBlank(message = "Refresh token is required")
        String refreshToken
) {
}
