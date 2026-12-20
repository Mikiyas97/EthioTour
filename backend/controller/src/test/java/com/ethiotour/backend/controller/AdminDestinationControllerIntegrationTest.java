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
class AdminDestinationControllerIntegrationTest {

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
                "admin.dest." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Admin User",
                Role.ADMIN,
                AccountStatus.ACTIVE,
                now,
                now
        ));
        User visitor = userRepository.save(User.registerVisitor(
                "visitor.dest." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Visitor User"
        ));

        adminToken = jwtTokenProvider.generateAccessToken(admin);
        visitorToken = jwtTokenProvider.generateAccessToken(visitor);
    }

    @Test
    void enforcesAdminAuthorizationAcrossAllDestinationCrudEndpoints() throws Exception {
        String payload = """
                {
                  "code": "ETD-AUTH-1",
                  "slug": "auth-test-destination",
                  "name": "Auth Test Destination",
                  "region": "Amhara",
                  "category": "Heritage",
                  "summary": "Summary text",
                  "description": "Description text"
                }
                """;
        String someId = "00000000-0000-0000-0001-000000000010";

        // Unauthenticated -> 401
        mockMvc.perform(post("/api/v1/admin/destinations").contentType(MediaType.APPLICATION_JSON).content(payload))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(get("/api/v1/admin/destinations"))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(get("/api/v1/admin/destinations/{id}", someId))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(put("/api/v1/admin/destinations/{id}", someId).contentType(MediaType.APPLICATION_JSON).content(payload))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(delete("/api/v1/admin/destinations/{id}", someId))
                .andExpect(status().isUnauthorized());

        // Visitor -> 403
        mockMvc.perform(post("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isForbidden());
        mockMvc.perform(get("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken))
                .andExpect(status().isForbidden());
        mockMvc.perform(get("/api/v1/admin/destinations/{id}", someId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken))
                .andExpect(status().isForbidden());
        mockMvc.perform(put("/api/v1/admin/destinations/{id}", someId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isForbidden());
        mockMvc.perform(delete("/api/v1/admin/destinations/{id}", someId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken))
                .andExpect(status().isForbidden());
    }

    @Test
    void performsFullDestinationCrudLifecycle() throws Exception {
        String createPayload = """
                {
                  "code": "ETD-901",
                  "slug": "Zegie-Peninsula-Test",
                  "name": "Zegie Peninsula Monasteries",
                  "region": "Amhara",
                  "category": "Heritage",
                  "summary": "Forested Lake Tana peninsula famed for painted monasteries.",
                  "description": "Historic lakeside forest with coffee groves and fourteenth-century churches.",
                  "highlights": ["Ura Kidane Mehret", "Forest trail"],
                  "bestTimeToVisit": "October to May",
                  "imageUrl": "/images/destinations/zegie.jpg",
                  "featured": true
                }
                """;

        // 1. CREATE -> 201
        MvcResult createResult = mockMvc.perform(post("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createPayload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.code").value("ETD-901"))
                .andExpect(jsonPath("$.data.slug").value("zegie-peninsula-test"))
                .andExpect(jsonPath("$.data.highlights.length()").value(2))
                .andExpect(jsonPath("$.data.featured").value(true))
                .andReturn();

        String createdId = JsonPath.read(createResult.getResponse().getContentAsString(), "$.data.id");

        // 2. GET ALL (including newly created record)
        mockMvc.perform(get("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .param("q", "zegie"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].id").value(createdId));

        // 3. GET BY ID
        mockMvc.perform(get("/api/v1/admin/destinations/{id}", createdId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(createdId))
                .andExpect(jsonPath("$.data.name").value("Zegie Peninsula Monasteries"));

        // 4. UPDATE
        String updatePayload = """
                {
                  "code": "ETD-901",
                  "slug": "zegie-peninsula-updated",
                  "name": "Zegie Peninsula & Forest Monasteries",
                  "region": "Amhara",
                  "category": "Culture",
                  "summary": "Updated summary for Zegie peninsula.",
                  "description": "Updated full description for Zegie peninsula.",
                  "highlights": ["Azuwa Maryam", "Coffee trail", "Boat trip"],
                  "bestTimeToVisit": "November to April",
                  "imageUrl": "/images/destinations/zegie-v2.jpg",
                  "featured": false
                }
                """;

        mockMvc.perform(put("/api/v1/admin/destinations/{id}", createdId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatePayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(createdId))
                .andExpect(jsonPath("$.data.slug").value("zegie-peninsula-updated"))
                .andExpect(jsonPath("$.data.category").value("Culture"))
                .andExpect(jsonPath("$.data.highlights.length()").value(3))
                .andExpect(jsonPath("$.data.featured").value(false));

        // 5. DELETE
        mockMvc.perform(delete("/api/v1/admin/destinations/{id}", createdId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        // Confirm deleted -> 404
        mockMvc.perform(get("/api/v1/admin/destinations/{id}", createdId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        // 6. CREATE WITHOUT CODE -> auto-generates next sequential ETD-XX code (ETD-54)
        String autoCodePayload = """
                {
                  "slug": "auto-code-destination-test",
                  "name": "Auto Code Destination",
                  "region": "Amhara",
                  "category": "Heritage",
                  "summary": "Summary for auto code test.",
                  "description": "Description for auto code test."
                }
                """;
        MvcResult autoCodeRes = mockMvc.perform(post("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(autoCodePayload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.code").value("ETD-54"))
                .andReturn();
        String autoCodeId = JsonPath.read(autoCodeRes.getResponse().getContentAsString(), "$.data.id");
        mockMvc.perform(delete("/api/v1/admin/destinations/{id}", autoCodeId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isOk());
    }

    @Test
    void validatesInputConflictsNotFoundAndOpenApiSpec() throws Exception {
        // Duplicate code against seeded ETD-10 -> 409
        String duplicateCode = """
                {
                  "code": "etd-10",
                  "slug": "unique-slug-conflict-check",
                  "name": "Duplicate Code",
                  "region": "Amhara",
                  "category": "Heritage",
                  "summary": "Summary",
                  "description": "Description"
                }
                """;
        mockMvc.perform(post("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(duplicateCode))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

        // Duplicate slug against seeded lalibela -> 409
        String duplicateSlug = """
                {
                  "code": "ETD-DUP-SLUG",
                  "slug": "lalibela-rock-hewn-churches",
                  "name": "Duplicate Slug",
                  "region": "Amhara",
                  "category": "Heritage",
                  "summary": "Summary",
                  "description": "Description"
                }
                """;
        mockMvc.perform(post("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(duplicateSlug))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

        // Invalid request body -> 400
        mockMvc.perform(post("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"code\":\" \",\"slug\":\"bad slug!\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // Highlight containing comma -> 400
        String commaHighlight = """
                {
                  "code": "ETD-BAD-HL",
                  "slug": "bad-highlight-dest",
                  "name": "Bad Highlight",
                  "region": "Amhara",
                  "category": "Heritage",
                  "summary": "Summary",
                  "description": "Description",
                  "highlights": ["One, Two"]
                }
                """;
        mockMvc.perform(post("/api/v1/admin/destinations")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(commaHighlight))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // Unknown UUID -> 404
        String missingId = "00000000-0000-0000-0099-000000000999";
        mockMvc.perform(get("/api/v1/admin/destinations/{id}", missingId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
        mockMvc.perform(delete("/api/v1/admin/destinations/{id}", missingId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        // Malformed UUID -> 400
        mockMvc.perform(get("/api/v1/admin/destinations/{id}", "not-a-uuid")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // OpenAPI docs include admin destination paths
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/api/v1/admin/destinations'].post").exists())
                .andExpect(jsonPath("$.paths['/api/v1/admin/destinations'].get").exists())
                .andExpect(jsonPath("$.paths['/api/v1/admin/destinations/{id}'].get").exists())
                .andExpect(jsonPath("$.paths['/api/v1/admin/destinations/{id}'].put").exists())
                .andExpect(jsonPath("$.paths['/api/v1/admin/destinations/{id}'].delete").exists());
    }
}
