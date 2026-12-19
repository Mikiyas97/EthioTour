package com.ethiotour.backend.controller;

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
class ItineraryControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    private String ownerToken;
    private String otherToken;

    @BeforeEach
    void setUpUsers() {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        User owner = userRepository.save(User.registerVisitor(
                "itin.owner." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Owner Visitor"
        ));
        User other = userRepository.save(User.registerVisitor(
                "itin.other." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Other Visitor"
        ));
        ownerToken = jwtTokenProvider.generateAccessToken(owner);
        otherToken = jwtTokenProvider.generateAccessToken(other);
    }

    @Test
    void requiresAuthenticationAndEnforcesOwnershipIsolation() throws Exception {
        String createPayload = """
                {
                  "title": "Lalibela Pilgrimage",
                  "description": "Four-day northern heritage trip",
                  "startDate": "2027-01-17",
                  "endDate": "2027-01-20",
                  "preferredCurrency": "ETB"
                }
                """;

        // Unauthenticated -> 401
        mockMvc.perform(get("/api/v1/itineraries"))
                .andExpect(status().isUnauthorized());
        mockMvc.perform(post("/api/v1/itineraries").contentType(MediaType.APPLICATION_JSON).content(createPayload))
                .andExpect(status().isUnauthorized());

        // Owner creates itinerary -> 201
        MvcResult created = mockMvc.perform(post("/api/v1/itineraries")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createPayload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.title").value("Lalibela Pilgrimage"))
                .andExpect(jsonPath("$.data.totalDays").value(4))
                .andExpect(jsonPath("$.data.preferredCurrency").value("ETB"))
                .andExpect(jsonPath("$.data.status").value("DRAFT"))
                .andReturn();

        String itineraryId = JsonPath.read(created.getResponse().getContentAsString(), "$.data.id");

        // Owner lists only own itineraries
        mockMvc.perform(get("/api/v1/itineraries")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].id").value(itineraryId));

        // Other user sees zero itineraries
        mockMvc.perform(get("/api/v1/itineraries")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + otherToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(0));

        // Other user forbidden from GET / PUT / DELETE
        mockMvc.perform(get("/api/v1/itineraries/{id}", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + otherToken))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));

        String updatePayload = """
                {
                  "title": "Tampered Title",
                  "description": "Should fail",
                  "startDate": "2027-01-17",
                  "endDate": "2027-01-21",
                  "preferredCurrency": "USD",
                  "status": "PLANNED"
                }
                """;
        mockMvc.perform(put("/api/v1/itineraries/{id}", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + otherToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatePayload))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));

        mockMvc.perform(delete("/api/v1/itineraries/{id}", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + otherToken))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));

        // Owner updates and deletes successfully
        mockMvc.perform(put("/api/v1/itineraries/{id}", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatePayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.title").value("Tampered Title"))
                .andExpect(jsonPath("$.data.totalDays").value(5))
                .andExpect(jsonPath("$.data.status").value("PLANNED"));

        mockMvc.perform(delete("/api/v1/itineraries/{id}", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        mockMvc.perform(get("/api/v1/itineraries/{id}", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }

    @Test
    void validatesItineraryPayloadsPaginationAndIdentifiers() throws Exception {
        // End date before start date -> 400
        String badDates = """
                {
                  "title": "Bad Range",
                  "startDate": "2027-05-10",
                  "endDate": "2027-05-05"
                }
                """;
        mockMvc.perform(post("/api/v1/itineraries")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(badDates))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // Invalid page size -> 400
        mockMvc.perform(get("/api/v1/itineraries")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .param("size", "51"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // Malformed UUID -> 400
        mockMvc.perform(get("/api/v1/itineraries/{id}", "not-a-uuid")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // Unknown UUID -> 404
        mockMvc.perform(get("/api/v1/itineraries/{id}", "00000000-0000-0000-0099-000000000999")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }
}
