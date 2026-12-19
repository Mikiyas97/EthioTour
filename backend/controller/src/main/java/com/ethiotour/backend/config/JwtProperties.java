package com.ethiotour.backend.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Externalized JWT signing and token lifetime configuration.
 */
@ConfigurationProperties(prefix = "app.jwt")
public record JwtProperties(
        String secret,
        long accessTokenExpirationMs,
        long refreshTokenExpirationMs
) {

    public JwtProperties {
        if (accessTokenExpirationMs <= 0) {
            accessTokenExpirationMs = 900_000L;
        }
        if (refreshTokenExpirationMs <= 0) {
            refreshTokenExpirationMs = 604_800_000L;
        }
    }
}
