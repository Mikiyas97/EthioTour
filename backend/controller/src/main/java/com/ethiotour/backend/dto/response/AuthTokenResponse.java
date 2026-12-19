package com.ethiotour.backend.dto.response;

/**
 * JWT authentication response containing access/refresh credentials and safe user summary.
 */
public record AuthTokenResponse(
        String accessToken,
        String refreshToken,
        String tokenType,
        long expiresInSeconds,
        UserSummaryResponse user
) {

    public static AuthTokenResponse bearer(
            String accessToken,
            String refreshToken,
            long expiresInSeconds,
            UserSummaryResponse user
    ) {
        return new AuthTokenResponse(accessToken, refreshToken, "Bearer", expiresInSeconds, user);
    }
}
