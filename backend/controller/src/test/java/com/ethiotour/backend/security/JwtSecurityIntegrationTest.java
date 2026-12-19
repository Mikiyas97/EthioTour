package com.ethiotour.backend.security;

import com.ethiotour.backend.config.JwtProperties;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.service.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class JwtSecurityIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private JwtProperties jwtProperties;

    @Test
    void validJwtAuthenticatesProtectedRequestWhileInvalidAndExpiredTokensReturn401() throws Exception {
        User activeUser = userRepository.save(User.registerVisitor(
                "jwt.active@example.com",
                passwordEncoder.encode("Password123"),
                "Active Visitor"
        ));
        String validToken = jwtTokenProvider.generateAccessToken(activeUser);

        // Passes SecurityFilterChain -> reaches DispatcherServlet (404 because placeholder route does not exist)
        mockMvc.perform(get("/api/v1/protected-placeholder")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + validToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        // Tampered token -> 401 ApiResponse
        mockMvc.perform(get("/api/v1/protected-placeholder")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + validToken + "tampered"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errorCode").value("UNAUTHORIZED"));

        // Expired token -> 401 ApiResponse
        String expiredToken = Jwts.builder()
                .subject(activeUser.getId().toString())
                .issuedAt(Date.from(Instant.now().minusSeconds(120)))
                .expiration(Date.from(Instant.now().minusSeconds(60)))
                .signWith(Keys.hmacShaKeyFor(jwtProperties.secret().getBytes(StandardCharsets.UTF_8)))
                .compact();

        mockMvc.perform(get("/api/v1/protected-placeholder")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + expiredToken))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.errorCode").value("UNAUTHORIZED"));
    }

    @Test
    void deactivatedUserTokenIsRejectedWith401() throws Exception {
        User user = User.registerVisitor(
                "jwt.inactive@example.com",
                passwordEncoder.encode("Password123"),
                "Inactive Visitor"
        );
        user.deactivate();
        userRepository.save(user);

        String token = jwtTokenProvider.generateAccessToken(user);

        mockMvc.perform(get("/api/v1/protected-placeholder")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.errorCode").value("UNAUTHORIZED"));
    }
}
