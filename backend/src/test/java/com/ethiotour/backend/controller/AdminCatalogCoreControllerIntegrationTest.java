package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.repository.UserRepository;
import com.ethiotour.backend.security.JwtTokenProvider;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.BeforeEach;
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

import java.time.Instant;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AdminCatalogCoreControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    private String adminToken;
    private String visitorToken;

    @BeforeEach
    void setUp() {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        Instant now = Instant.now();
        User admin = userRepository.save(new User(
                UUID.randomUUID(),
                "admin.core." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Core Admin",
                Role.ADMIN,
                AccountStatus.ACTIVE,
                now,
                now
        ));
        User visitor = userRepository.save(User.registerVisitor(
                "visitor.core." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Core Visitor"
        ));
        adminToken = jwtTokenProvider.generateAccessToken(admin);
        visitorToken = jwtTokenProvider.generateAccessToken(visitor);
    }

    @Test
    void destinationAdminCrudEnforcesRoleValidationAndUniqueness() throws Exception {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        String code = "DST-" + suffix.toUpperCase();
        String slug = "admin-dest-" + suffix;
        String payload = """
                {
                  "code": "%s",
                  "slug": "%s",
                  "name": "Wenchi Crater Lake",
                  "region": "Oromia",
                  "category": "NATURE",
                  "summary": "Scenic volcanic crater lake surrounded by lush highlands.",
                  "description": "High-altitude crater lake offering hiking, boat rides, and hot springs.",
                  "highlights": "Boat trips, Horseback riding",
                  "bestTimeToVisit": "October to May",
                  "imageUrl": "https://example.com/wenchi.jpg",
                  "featured": true
                }
                """.formatted(code, slug);

        // Unauthenticated -> 401
        mockMvc.perform(post("/api/v1/admin/destinations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isUnauthorized());

        // Visitor -> 403
        mockMvc.perform(post("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));

        // Invalid slug -> 400
        String invalidSlugPayload = payload.replace(slug, "Invalid Slug!");
        mockMvc.perform(post("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidSlugPayload))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // Admin creates -> 201
        MvcResult created = mockMvc.perform(post("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.slug").value(slug))
                .andExpect(jsonPath("$.data.code").value(code))
                .andExpect(jsonPath("$.data.featured").value(true))
                .andReturn();
        String id = JsonPath.read(created.getResponse().getContentAsString(), "$.data.id");

        // Duplicate slug -> 409
        String dupSlugPayload = payload.replace(code, "DST2-" + suffix.toUpperCase());
        mockMvc.perform(post("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(dupSlugPayload))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

        // Duplicate code -> 409
        String dupCodePayload = payload.replace(slug, "other-dest-" + suffix);
        mockMvc.perform(post("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(dupCodePayload))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

        // Update keeping own slug & code -> 200
        String updatedPayload = payload.replace("Wenchi Crater Lake", "Wenchi Crater Lake Updated");
        mockMvc.perform(put("/api/v1/admin/destinations/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("Wenchi Crater Lake Updated"));

        // Visitor cannot update or delete -> 403
        mockMvc.perform(put("/api/v1/admin/destinations/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedPayload))
                .andExpect(status().isForbidden());
        mockMvc.perform(delete("/api/v1/admin/destinations/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken))
                .andExpect(status().isForbidden());

        // Delete -> 200
        mockMvc.perform(delete("/api/v1/admin/destinations/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk());

        // Delete/Update missing ID -> 404
        mockMvc.perform(delete("/api/v1/admin/destinations/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
        mockMvc.perform(put("/api/v1/admin/destinations/{id}", UUID.randomUUID())
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedPayload))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }

    @Test
    void experienceAdminCrudEnforcesRoleValidationAndUniqueness() throws Exception {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        // Create a valid destination to link
        String destPayload = """
                {
                  "code": "DX-%s",
                  "slug": "exp-dest-%s",
                  "name": "Bale Trailhead",
                  "region": "Oromia",
                  "category": "WILDLIFE",
                  "summary": "Gateway to Bale Mountains National Park.",
                  "description": "Starting point for high-altitude wildlife treks."
                }
                """.formatted(suffix.toUpperCase(), suffix);
        MvcResult destResult = mockMvc.perform(post("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(destPayload))
                .andExpect(status().isCreated())
                .andReturn();
        String destinationId = JsonPath.read(destResult.getResponse().getContentAsString(), "$.data.id");
        try {
            String slug = "admin-exp-" + suffix;
            String payload = """
                    {
                      "slug": "%s",
                      "name": "Sanetti Plateau Wolf Trek",
                      "region": "Oromia",
                      "category": "ADVENTURE",
                      "destinationId": "%s",
                      "durationHours": 6,
                      "priceUsd": 145.50,
                      "summary": "Guided trek to observe Ethiopian wolves on the plateau.",
                      "description": "Full-day alpine hike led by local park rangers."
                    }
                    """.formatted(slug, destinationId);

            // Visitor -> 403
            mockMvc.perform(post("/api/v1/admin/experiences")
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(payload))
                    .andExpect(status().isForbidden());

            // Missing destination FK -> 404
            String missingDestPayload = payload.replace(destinationId, UUID.randomUUID().toString());
            mockMvc.perform(post("/api/v1/admin/experiences")
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(missingDestPayload))
                    .andExpect(status().isNotFound())
                    .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

            // Create -> 201
            MvcResult created = mockMvc.perform(post("/api/v1/admin/experiences")
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(payload))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.data.slug").value(slug))
                    .andExpect(jsonPath("$.data.durationHours").value(6))
                    .andExpect(jsonPath("$.data.priceUsd").value(145.50))
                    .andReturn();
            String id = JsonPath.read(created.getResponse().getContentAsString(), "$.data.id");

            // Duplicate slug -> 409
            mockMvc.perform(post("/api/v1/admin/experiences")
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(payload))
                    .andExpect(status().isConflict())
                    .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

            // Update -> 200
            String updatePayload = payload.replace("145.50", "160.00");
            mockMvc.perform(put("/api/v1/admin/experiences/{id}", id)
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(updatePayload))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.priceUsd").value(160.00));

            // Delete -> 200, then missing -> 404
            mockMvc.perform(delete("/api/v1/admin/experiences/{id}", id)
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                    .andExpect(status().isOk());
            mockMvc.perform(delete("/api/v1/admin/experiences/{id}", id)
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                    .andExpect(status().isNotFound())
                    .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
        } finally {
            mockMvc.perform(delete("/api/v1/admin/destinations/{id}", destinationId)
                            .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                    .andExpect(status().isOk());
        }
    }

    @Test
    void tourPackageAdminCrudEnforcesRoleValidationUniquenessAndOpenApi() throws Exception {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        String slug = "admin-pkg-" + suffix;
        String payload = """
                {
                  "slug": "%s",
                  "name": "Historic North Circuit",
                  "region": "Amhara",
                  "category": "HERITAGE",
                  "durationDays": 7,
                  "basePriceUsd": 1299.00,
                  "summary": "Explore Lalibela, Gondar, and Axum heritage sites.",
                  "description": "Guided 7-day itinerary covering Ethiopia's northern historic circuit.",
                  "highlights": "Lalibela churches, Fasil Ghebbi, Stelae field"
                }
                """.formatted(slug);

        // Visitor -> 403
        mockMvc.perform(post("/api/v1/admin/packages")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isForbidden());

        // Create -> 201
        MvcResult created = mockMvc.perform(post("/api/v1/admin/packages")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.slug").value(slug))
                .andExpect(jsonPath("$.data.durationDays").value(7))
                .andReturn();
        String id = JsonPath.read(created.getResponse().getContentAsString(), "$.data.id");

        // Duplicate slug -> 409
        mockMvc.perform(post("/api/v1/admin/packages")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

        // Update -> 200
        String updatedPayload = payload.replace("1299.00", "1399.00");
        mockMvc.perform(put("/api/v1/admin/packages/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.basePriceUsd").value(1399.00));

        // Update missing -> 404
        mockMvc.perform(put("/api/v1/admin/packages/{id}", UUID.randomUUID())
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedPayload))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        // Delete -> 200, then missing -> 404
        mockMvc.perform(delete("/api/v1/admin/packages/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk());
        mockMvc.perform(delete("/api/v1/admin/packages/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        // Verify OpenAPI documents all three admin resources
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/api/v1/admin/destinations'].post").exists())
                .andExpect(jsonPath("$.paths['/api/v1/admin/experiences'].post").exists())
                .andExpect(jsonPath("$.paths['/api/v1/admin/packages'].post").exists());
    }
}
