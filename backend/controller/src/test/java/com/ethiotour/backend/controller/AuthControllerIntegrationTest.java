package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.domain.model.RefreshToken;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.service.repository.RefreshTokenRepository;
import com.ethiotour.backend.service.repository.UserRepository;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.HexFormat;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AuthControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void registerCreatesVisitorIgnoringAdminRoleAndHidingPasswordHash() throws Exception {
        String payload = """
                {
                  "fullName": "Selamawit Tadesse",
                  "email": "Selam.Test@Example.COM",
                  "password": "Password123",
                  "role": "ADMIN"
                }
                """;

        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.email").value("selam.test@example.com"))
                .andExpect(jsonPath("$.data.fullName").value("Selamawit Tadesse"))
                .andExpect(jsonPath("$.data.role").value("VISITOR"))
                .andExpect(jsonPath("$.data.status").value("ACTIVE"))
                .andExpect(jsonPath("$.data.passwordHash").doesNotExist());

        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));
    }

    @Test
    void registerRejectsWeakPasswordAndInvalidEmail() throws Exception {
        String payload = """
                {
                  "fullName": " ",
                  "email": "not-an-email",
                  "password": "weak"
                }
                """;

        mockMvc.perform(post("/api/v1/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.errors").isArray());
    }

    @Test
    void loginIssuesTokensForActiveVisitorAndAdminAndRejectsInvalidOrDeactivated() throws Exception {
        userRepository.save(User.registerVisitor(
                "login.visitor@example.com",
                passwordEncoder.encode("Password123"),
                "Login Visitor"
        ));

        Instant now = Instant.now();
        userRepository.save(new User(
                UUID.randomUUID(),
                "login.admin@example.com",
                passwordEncoder.encode("AdminPass123"),
                "Admin User",
                Role.ADMIN,
                AccountStatus.ACTIVE,
                now,
                now
        ));

        User deactivated = User.registerVisitor(
                "login.disabled@example.com",
                passwordEncoder.encode("Password123"),
                "Disabled User"
        );
        deactivated.deactivate();
        userRepository.save(deactivated);

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"LOGIN.VISITOR@example.com\",\"password\":\"Password123\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.accessToken").isNotEmpty())
                .andExpect(jsonPath("$.data.refreshToken").isNotEmpty())
                .andExpect(jsonPath("$.data.tokenType").value("Bearer"))
                .andExpect(jsonPath("$.data.user.role").value("VISITOR"))
                .andExpect(jsonPath("$.data.user.passwordHash").doesNotExist());

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"login.admin@example.com\",\"password\":\"AdminPass123\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.user.role").value("ADMIN"));

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"unknown@example.com\",\"password\":\"Password123\"}"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.errorCode").value("UNAUTHORIZED"));

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"login.visitor@example.com\",\"password\":\"WrongPass1\"}"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.errorCode").value("UNAUTHORIZED"));

        // Wrong password on deactivated account must still return 401 (no user-state enumeration)
        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"login.disabled@example.com\",\"password\":\"WrongPass1\"}"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.errorCode").value("UNAUTHORIZED"));

        // Valid credentials on deactivated account return 403 Forbidden
        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"login.disabled@example.com\",\"password\":\"Password123\"}"))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));
    }

    @Test
    void refreshRotatesTokenAndLogoutRevokesFurtherUse() throws Exception {
        User user = userRepository.save(User.registerVisitor(
                "refresh.user@example.com",
                passwordEncoder.encode("Password123"),
                "Refresh User"
        ));

        MvcResult loginResult = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"refresh.user@example.com\",\"password\":\"Password123\"}"))
                .andExpect(status().isOk())
                .andReturn();

        String initialRefreshToken = JsonPath.read(loginResult.getResponse().getContentAsString(), "$.data.refreshToken");

        // Verify SHA-256 hash stored, not raw token
        assertThat(refreshTokenRepository.findByTokenHash(initialRefreshToken)).isEmpty();

        MvcResult refreshResult = mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"refreshToken\":\"" + initialRefreshToken + "\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.accessToken").isNotEmpty())
                .andExpect(jsonPath("$.data.refreshToken").isNotEmpty())
                .andReturn();

        String rotatedRefreshToken = JsonPath.read(refreshResult.getResponse().getContentAsString(), "$.data.refreshToken");
        assertThat(rotatedRefreshToken).isNotEqualTo(initialRefreshToken);

        // Old rotated token can no longer be used
        mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"refreshToken\":\"" + initialRefreshToken + "\"}"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.errorCode").value("UNAUTHORIZED"));

        // Logout invalidates the current refresh token
        mockMvc.perform(post("/api/v1/auth/logout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"refreshToken\":\"" + rotatedRefreshToken + "\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"refreshToken\":\"" + rotatedRefreshToken + "\"}"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.errorCode").value("UNAUTHORIZED"));

        // Expired token rejected with 401
        String expiredRaw = "expired-opaque-token";
        String expiredHash = HexFormat.of().formatHex(
                MessageDigest.getInstance("SHA-256").digest(expiredRaw.getBytes(StandardCharsets.UTF_8)));
        refreshTokenRepository.save(RefreshToken.issue(user.getId(), expiredHash, Instant.now().minusSeconds(30)));

        mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"refreshToken\":\"" + expiredRaw + "\"}"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.errorCode").value("UNAUTHORIZED"));
    }

    @Test
    void meReturnsCurrentUserAndAdminRoutesEnforceRoleAdmin() throws Exception {
        userRepository.save(User.registerVisitor(
                "me.visitor@example.com",
                passwordEncoder.encode("Password123"),
                "Visitor Me"
        ));
        Instant now = Instant.now();
        userRepository.save(new User(
                UUID.randomUUID(),
                "me.admin@example.com",
                passwordEncoder.encode("AdminPass123"),
                "Admin Me",
                Role.ADMIN,
                AccountStatus.ACTIVE,
                now,
                now
        ));

        MvcResult visitorLogin = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"me.visitor@example.com\",\"password\":\"Password123\"}"))
                .andExpect(status().isOk())
                .andReturn();
        String visitorToken = JsonPath.read(visitorLogin.getResponse().getContentAsString(), "$.data.accessToken");

        MvcResult adminLogin = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"me.admin@example.com\",\"password\":\"AdminPass123\"}"))
                .andExpect(status().isOk())
                .andReturn();
        String adminToken = JsonPath.read(adminLogin.getResponse().getContentAsString(), "$.data.accessToken");

        // Unauthenticated /me -> 401
        mockMvc.perform(get("/api/v1/auth/me"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.errorCode").value("UNAUTHORIZED"));

        // Valid visitor JWT on /me -> 200
        mockMvc.perform(get("/api/v1/auth/me")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.email").value("me.visitor@example.com"))
                .andExpect(jsonPath("$.data.role").value("VISITOR"))
                .andExpect(jsonPath("$.data.status").value("ACTIVE"))
                .andExpect(jsonPath("$.data.passwordHash").doesNotExist());

        // Visitor on /api/v1/admin/** -> 403 Forbidden
        mockMvc.perform(get("/api/v1/admin/placeholder")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));

        // Admin passes RBAC filter on /api/v1/admin/**
        mockMvc.perform(get("/api/v1/admin/placeholder")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isNotFound());
    }
}
