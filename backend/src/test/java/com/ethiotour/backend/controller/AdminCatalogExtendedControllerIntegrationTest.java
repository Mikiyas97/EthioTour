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
class AdminCatalogExtendedControllerIntegrationTest {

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
                "admin.ext." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Extended Admin",
                Role.ADMIN,
                AccountStatus.ACTIVE,
                now,
                now
        ));
        User visitor = userRepository.save(User.registerVisitor(
                "visitor.ext." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Extended Visitor"
        ));
        adminToken = jwtTokenProvider.generateAccessToken(admin);
        visitorToken = jwtTokenProvider.generateAccessToken(visitor);
    }

    @Test
    void eventAdminCrudEnforcesRoleValidationAndUniqueness() throws Exception {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        String slug = "admin-event-" + suffix;
        String payload = """
                {
                  "slug": "%s",
                  "name": "Meskel Celebration",
                  "region": "Addis Ababa",
                  "category": "FESTIVAL",
                  "eventMonth": "September",
                  "eventDate": "2027-09-27",
                  "location": "Meskel Square",
                  "summary": "Annual commemoration featuring the Demera bonfire.",
                  "description": "UNESCO-inscribed cultural and religious celebration."
                }
                """.formatted(slug);

        // Unauthenticated -> 401
        mockMvc.perform(post("/api/v1/admin/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isUnauthorized());

        // Visitor -> 403
        mockMvc.perform(post("/api/v1/admin/events")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));

        // Invalid slug -> 400
        mockMvc.perform(post("/api/v1/admin/events")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload.replace(slug, "Bad Slug!")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // Create -> 201
        MvcResult created = mockMvc.perform(post("/api/v1/admin/events")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.slug").value(slug))
                .andExpect(jsonPath("$.data.location").value("Meskel Square"))
                .andReturn();
        String id = JsonPath.read(created.getResponse().getContentAsString(), "$.data.id");

        // Duplicate slug -> 409
        mockMvc.perform(post("/api/v1/admin/events")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

        // Update -> 200
        String updatedPayload = payload.replace("Meskel Square", "Meskel Square, Addis Ababa");
        mockMvc.perform(put("/api/v1/admin/events/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.location").value("Meskel Square, Addis Ababa"));

        // Visitor cannot update/delete -> 403
        mockMvc.perform(put("/api/v1/admin/events/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedPayload))
                .andExpect(status().isForbidden());
        mockMvc.perform(delete("/api/v1/admin/events/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken))
                .andExpect(status().isForbidden());

        // Delete -> 200, missing -> 404
        mockMvc.perform(delete("/api/v1/admin/events/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk());
        mockMvc.perform(delete("/api/v1/admin/events/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
        mockMvc.perform(put("/api/v1/admin/events/{id}", UUID.randomUUID())
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedPayload))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }

    @Test
    void foodCultureAdminCrudEnforcesRoleValidationAndUniqueness() throws Exception {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        String slug = "admin-food-" + suffix;
        String payload = """
                {
                  "slug": "%s",
                  "name": "Doro Wat",
                  "region": "National",
                  "category": "CUISINE",
                  "itemType": "DISH",
                  "summary": "Classic spiced chicken stew served with injera.",
                  "description": "Slow-simmered berbere chicken stew traditionally shared on holidays."
                }
                """.formatted(slug);

        // Visitor -> 403
        mockMvc.perform(post("/api/v1/admin/food-culture")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isForbidden());

        // Create -> 201
        MvcResult created = mockMvc.perform(post("/api/v1/admin/food-culture")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.slug").value(slug))
                .andExpect(jsonPath("$.data.itemType").value("DISH"))
                .andReturn();
        String id = JsonPath.read(created.getResponse().getContentAsString(), "$.data.id");

        // Duplicate slug -> 409
        mockMvc.perform(post("/api/v1/admin/food-culture")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

        // Update -> 200
        String updatedPayload = payload.replace("Doro Wat", "Traditional Doro Wat");
        mockMvc.perform(put("/api/v1/admin/food-culture/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("Traditional Doro Wat"));

        // Delete -> 200, missing -> 404
        mockMvc.perform(delete("/api/v1/admin/food-culture/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk());
        mockMvc.perform(delete("/api/v1/admin/food-culture/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }

    @Test
    void accommodationAdminCrudEnforcesRoleValidationUniquenessAndOpenApi() throws Exception {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        String slug = "admin-stay-" + suffix;
        String payload = """
                {
                  "slug": "%s",
                  "name": "Simien Eco Lodge",
                  "region": "Amhara",
                  "category": "LODGING",
                  "accommodationType": "ECO_LODGE",
                  "priceTier": "MID_RANGE",
                  "nightlyRateUsd": 180.00,
                  "summary": "High-altitude lodge overlooking the Simien escarpment.",
                  "description": "Sustainable stone bungalows near prime trekking trails."
                }
                """.formatted(slug);

        // Visitor -> 403
        mockMvc.perform(post("/api/v1/admin/accommodations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isForbidden());

        // Negative rate -> 400
        mockMvc.perform(post("/api/v1/admin/accommodations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload.replace("180.00", "-10.00")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // Create -> 201
        MvcResult created = mockMvc.perform(post("/api/v1/admin/accommodations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.slug").value(slug))
                .andExpect(jsonPath("$.data.nightlyRateUsd").value(180.00))
                .andReturn();
        String id = JsonPath.read(created.getResponse().getContentAsString(), "$.data.id");

        // Duplicate slug -> 409
        mockMvc.perform(post("/api/v1/admin/accommodations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

        // Update -> 200
        String updatedPayload = payload.replace("180.00", "210.50");
        mockMvc.perform(put("/api/v1/admin/accommodations/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.nightlyRateUsd").value(210.50));

        // Update missing -> 404
        mockMvc.perform(put("/api/v1/admin/accommodations/{id}", UUID.randomUUID())
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedPayload))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        // Delete -> 200, missing -> 404
        mockMvc.perform(delete("/api/v1/admin/accommodations/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk());
        mockMvc.perform(delete("/api/v1/admin/accommodations/{id}", id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        // OpenAPI docs include all three extended admin paths
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/api/v1/admin/events'].post").exists())
                .andExpect(jsonPath("$.paths['/api/v1/admin/food-culture'].post").exists())
                .andExpect(jsonPath("$.paths['/api/v1/admin/accommodations'].post").exists());
    }
}
