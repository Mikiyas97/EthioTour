package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.enums.Role;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.service.repository.UserRepository;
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
class AdminEventControllerIntegrationTest {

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
    void setUpTokens() {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        Instant now = Instant.now();

        User admin = userRepository.save(new User(
                UUID.randomUUID(),
                "admin.event." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Admin User",
                Role.ADMIN,
                AccountStatus.ACTIVE,
                now,
                now
        ));
        User visitor = userRepository.save(User.registerVisitor(
                "visitor.event." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Visitor User"
        ));

        adminToken = jwtTokenProvider.generateAccessToken(admin);
        visitorToken = jwtTokenProvider.generateAccessToken(visitor);
    }

    @Test
    void enforcesAdminAuthorizationAcrossAllEventCrudEndpoints() throws Exception {
        String payload = """
                {
                  "slug": "auth-test-event",
                  "name": "Auth Test Event",
                  "region": "Addis Ababa",
                  "category": "Cultural",
                  "eventMonth": "May",
                  "eventDate": "2027-05-10",
                  "location": "Addis Ababa",
                  "summary": "Summary text",
                  "description": "Description text"
                }
                """;
        String someId = "00000000-0000-0000-0004-000000000001";

        // Unauthenticated -> 401
        mockMvc.perform(post("/api/v1/admin/events").contentType(MediaType.APPLICATION_JSON).content(payload))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(get("/api/v1/admin/events"))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(get("/api/v1/admin/events/{id}", someId))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(put("/api/v1/admin/events/{id}", someId).contentType(MediaType.APPLICATION_JSON).content(payload))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(delete("/api/v1/admin/events/{id}", someId))
                .andExpect(status().isUnauthorized());

        // Visitor -> 403
        mockMvc.perform(post("/api/v1/admin/events")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isForbidden());
        mockMvc.perform(get("/api/v1/admin/events")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken))
                .andExpect(status().isForbidden());
        mockMvc.perform(get("/api/v1/admin/events/{id}", someId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken))
                .andExpect(status().isForbidden());
        mockMvc.perform(put("/api/v1/admin/events/{id}", someId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isForbidden());
        mockMvc.perform(delete("/api/v1/admin/events/{id}", someId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken))
                .andExpect(status().isForbidden());
    }

    @Test
    void performsFullEventCrudLifecycle() throws Exception {
        String createPayload = """
                {
                  "slug": "Ashenda-Festival-2027",
                  "name": "Ashenda Festival",
                  "region": "Tigray",
                  "category": "Cultural",
                  "eventMonth": "August",
                  "eventDate": "2027-08-22",
                  "location": "Mekelle, Tigray",
                  "summary": "Joyous northern Ethiopian festival celebrating young women and music.",
                  "description": "Traditional drumming, songs, braided hairstyles, and colorful dresses across Mekelle.",
                  "imageUrl": "/images/events/ashenda.jpg"
                }
                """;

        // 1. CREATE -> 201
        MvcResult createResult = mockMvc.perform(post("/api/v1/admin/events")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createPayload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.slug").value("ashenda-festival-2027"))
                .andExpect(jsonPath("$.data.eventMonth").value("August"))
                .andExpect(jsonPath("$.data.eventDate").value("2027-08-22"))
                .andReturn();

        String createdId = JsonPath.read(createResult.getResponse().getContentAsString(), "$.data.id");

        // 2. GET ALL (filterable by region and eventMonth)
        mockMvc.perform(get("/api/v1/admin/events")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .param("region", "tigray")
                        .param("eventMonth", "august"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].id").value(createdId));

        // 3. GET BY ID
        mockMvc.perform(get("/api/v1/admin/events/{id}", createdId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(createdId))
                .andExpect(jsonPath("$.data.name").value("Ashenda Festival"));

        // 4. UPDATE
        String updatePayload = """
                {
                  "slug": "ashenda-festival-updated",
                  "name": "Ashenda Cultural Festival",
                  "region": "Tigray",
                  "category": "Heritage",
                  "eventMonth": "August",
                  "eventDate": "2027-08-23",
                  "location": "Mekelle City Center",
                  "summary": "Updated summary for Ashenda Cultural Festival.",
                  "description": "Updated description for Ashenda Cultural Festival.",
                  "imageUrl": "/images/events/ashenda-v2.jpg"
                }
                """;

        mockMvc.perform(put("/api/v1/admin/events/{id}", createdId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatePayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(createdId))
                .andExpect(jsonPath("$.data.slug").value("ashenda-festival-updated"))
                .andExpect(jsonPath("$.data.category").value("Heritage"))
                .andExpect(jsonPath("$.data.eventDate").value("2027-08-23"))
                .andExpect(jsonPath("$.data.location").value("Mekelle City Center"));

        // 5. DELETE
        mockMvc.perform(delete("/api/v1/admin/events/{id}", createdId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        // Confirm deleted -> 404
        mockMvc.perform(get("/api/v1/admin/events/{id}", createdId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }

    @Test
    void validatesInputConflictsNotFoundAndOpenApiSpec() throws Exception {
        // Duplicate slug against seeded timkat -> 409
        String duplicateSlug = """
                {
                  "slug": "timkat-epiphany-gondar",
                  "name": "Duplicate Event",
                  "region": "Amhara",
                  "category": "Religious",
                  "eventMonth": "January",
                  "location": "Gondar",
                  "summary": "Summary",
                  "description": "Description"
                }
                """;
        mockMvc.perform(post("/api/v1/admin/events")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(duplicateSlug))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

        // Invalid request body -> 400
        mockMvc.perform(post("/api/v1/admin/events")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"slug\":\"invalid slug!\",\"name\":\" \"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // Unknown UUID -> 404
        String missingId = "00000000-0000-0000-0099-000000000999";
        mockMvc.perform(get("/api/v1/admin/events/{id}", missingId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
        mockMvc.perform(delete("/api/v1/admin/events/{id}", missingId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        // Malformed UUID -> 400
        mockMvc.perform(get("/api/v1/admin/events/{id}", "not-a-uuid")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // OpenAPI docs include admin event paths
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/api/v1/admin/events'].post").exists())
                .andExpect(jsonPath("$.paths['/api/v1/admin/events'].get").exists())
                .andExpect(jsonPath("$.paths['/api/v1/admin/events/{id}'].get").exists())
                .andExpect(jsonPath("$.paths['/api/v1/admin/events/{id}'].put").exists())
                .andExpect(jsonPath("$.paths['/api/v1/admin/events/{id}'].delete").exists());
    }
}
