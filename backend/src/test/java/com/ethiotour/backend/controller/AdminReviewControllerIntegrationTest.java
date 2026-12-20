package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.enums.ContentType;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.domain.model.Review;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.repository.ReviewRepository;
import com.ethiotour.backend.repository.UserRepository;
import com.ethiotour.backend.repository.jpa.UserJpaRepository;
import com.ethiotour.backend.security.JwtTokenProvider;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AdminReviewControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserJpaRepository userJpaRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Test
    void adminListsAndModeratesReviewsWhileVisitorIsForbidden() throws Exception {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        Instant now = Instant.now();
        User admin = userRepository.save(new User(
                UUID.randomUUID(),
                "adm.rev.admin." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Review Admin",
                Role.ADMIN,
                AccountStatus.ACTIVE,
                now,
                now
        ));
        User visitor = userRepository.save(User.registerVisitor(
                "adm.rev.visitor." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Review Visitor"
        ));
        String adminToken = jwtTokenProvider.generateAccessToken(admin);
        String visitorToken = jwtTokenProvider.generateAccessToken(visitor);

        try {
            Review pendingForApproval = reviewRepository.save(Review.createPending(
                    visitor.getId(), ContentType.DESTINATION, UUID.randomUUID(), 5, "Wonder", "Incredible"));
            Review pendingForRejection = reviewRepository.save(Review.createPending(
                    visitor.getId(), ContentType.EXPERIENCE, UUID.randomUUID(), 1, "Spam", "Buy links"));

            // Unauthenticated -> 401
            mockMvc.perform(get("/api/v1/admin/reviews"))
                    .andExpect(status().isUnauthorized());

            // Visitor -> 403 on list and moderate
            mockMvc.perform(get("/api/v1/admin/reviews")
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken))
                    .andExpect(status().isForbidden())
                    .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));
            mockMvc.perform(patch("/api/v1/admin/reviews/{id}/moderate", pendingForApproval.getId())
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{\"moderationStatus\":\"APPROVED\"}"))
                    .andExpect(status().isForbidden())
                    .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));

            // Admin lists PENDING reviews with pagination
            mockMvc.perform(get("/api/v1/admin/reviews")
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                            .param("moderationStatus", "PENDING")
                            .param("page", "0")
                            .param("size", "10"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.totalElements").value(2));

            // Invalid moderation status (PENDING) -> 400
            mockMvc.perform(patch("/api/v1/admin/reviews/{id}/moderate", pendingForApproval.getId())
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{\"moderationStatus\":\"PENDING\"}"))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

            // Missing moderation status -> 400
            mockMvc.perform(patch("/api/v1/admin/reviews/{id}/moderate", pendingForApproval.getId())
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{}"))
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

            // Missing review -> 404
            mockMvc.perform(patch("/api/v1/admin/reviews/{id}/moderate", UUID.randomUUID())
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{\"moderationStatus\":\"APPROVED\"}"))
                    .andExpect(status().isNotFound())
                    .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

            // Approve review -> records authenticated admin ID (ignoring any spoofed moderatedBy field)
            UUID spoofedModeratorId = UUID.randomUUID();
            mockMvc.perform(patch("/api/v1/admin/reviews/{id}/moderate", pendingForApproval.getId())
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{\"moderationStatus\":\"APPROVED\",\"moderatedBy\":\"" + spoofedModeratorId + "\"}"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.moderationStatus").value("APPROVED"))
                    .andExpect(jsonPath("$.data.moderatedBy").value(admin.getId().toString()))
                    .andExpect(jsonPath("$.data.moderatedAt").isNotEmpty());

            // Reject review -> records authenticated admin ID and timestamp
            mockMvc.perform(patch("/api/v1/admin/reviews/{id}/moderate", pendingForRejection.getId())
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{\"moderationStatus\":\"REJECTED\"}"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.moderationStatus").value("REJECTED"))
                    .andExpect(jsonPath("$.data.moderatedBy").value(admin.getId().toString()))
                    .andExpect(jsonPath("$.data.moderatedAt").isNotEmpty());

            // Filter by APPROVED returns 1
            mockMvc.perform(get("/api/v1/admin/reviews")
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                            .param("moderationStatus", "APPROVED"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.totalElements").value(1))
                    .andExpect(jsonPath("$.data.content[0].id").value(pendingForApproval.getId().toString()));

            // OpenAPI includes admin review moderation endpoints
            mockMvc.perform(get("/v3/api-docs"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.paths['/api/v1/admin/reviews'].get").exists())
                    .andExpect(jsonPath("$.paths['/api/v1/admin/reviews/{id}/moderate'].patch").exists());
        } finally {
            userJpaRepository.deleteById(visitor.getId());
            userJpaRepository.deleteById(admin.getId());
        }
    }
}
