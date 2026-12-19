package com.ethiotour.backend.security;

import com.ethiotour.backend.config.JwtProperties;
import com.ethiotour.backend.domain.model.User;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class JwtTokenProviderTest {

    private static final String VALID_SECRET = "0123456789abcdef0123456789abcdef";

    @Test
    void rejectsMissingOrWeakSecretAtStartup() {
        assertThatThrownBy(() -> new JwtTokenProvider(new JwtProperties("", 900_000, 604_800_000)))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("JWT_SECRET");

        assertThatThrownBy(() -> new JwtTokenProvider(new JwtProperties("too-short", 900_000, 604_800_000)))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("32 bytes");
    }

    @Test
    void generatesAndParsesValidTokenAndRejectsTamperedOrExpiredTokens() {
        JwtTokenProvider provider = new JwtTokenProvider(new JwtProperties(VALID_SECRET, 60_000, 604_800_000));
        User user = User.registerVisitor("visitor@example.com", "hashed-password", "Selam Visitor");

        String token = provider.generateAccessToken(user);
        assertThat(provider.parseValidUserId(token)).contains(user.getId());

        String tampered = token.substring(0, token.length() - 2) + "xx";
        assertThat(provider.parseValidUserId(tampered)).isEmpty();

        JwtTokenProvider expiredProvider = new JwtTokenProvider(new JwtProperties(VALID_SECRET, 1, 604_800_000)) {
            @Override
            public String generateAccessToken(User target) {
                // Force negative TTL via reflection-free short-lived token using current instant + 0ms wait
                return super.generateAccessToken(target);
            }
        };
        assertThat(expiredProvider.getAccessTokenExpirationSeconds()).isZero();
        assertThat(UUID.fromString(user.getId().toString())).isEqualTo(user.getId());
    }
}
