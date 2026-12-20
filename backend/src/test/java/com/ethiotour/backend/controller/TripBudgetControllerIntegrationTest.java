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
class TripBudgetControllerIntegrationTest {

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
    private String itineraryId;

    @BeforeEach
    void setUp() throws Exception {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        User owner = userRepository.save(User.registerVisitor(
                "budget.owner." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Budget Owner"
        ));
        User other = userRepository.save(User.registerVisitor(
                "budget.other." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Budget Other"
        ));
        ownerToken = jwtTokenProvider.generateAccessToken(owner);
        otherToken = jwtTokenProvider.generateAccessToken(other);

        String createItinerary = """
                {
                  "title": "Bale & Rift Lakes",
                  "startDate": "2027-02-10",
                  "endDate": "2027-02-14",
                  "preferredCurrency": "USD"
                }
                """;
        MvcResult result = mockMvc.perform(post("/api/v1/itineraries")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createItinerary))
                .andExpect(status().isCreated())
                .andReturn();
        itineraryId = JsonPath.read(result.getResponse().getContentAsString(), "$.data.id");
    }

    @Test
    void managesTripBudgetItemsSummariesOwnershipAndOpenApi() throws Exception {
        // Unauthenticated -> 401
        mockMvc.perform(get("/api/v1/itineraries/{id}/budget", itineraryId))
                .andExpect(status().isUnauthorized());

        // Missing budget -> 404
        mockMvc.perform(get("/api/v1/itineraries/{id}/budget", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        // Upsert budget
        String budgetPayload = """
                {
                  "currency": "USD",
                  "totalBudget": 500.00,
                  "notes": "Mid-range lodge budget"
                }
                """;
        mockMvc.perform(put("/api/v1/itineraries/{id}/budget", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(budgetPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalBudget").value(500.00))
                .andExpect(jsonPath("$.data.allocatedAmount").value(0.00))
                .andExpect(jsonPath("$.data.remainingAmount").value(500.00))
                .andExpect(jsonPath("$.data.overBudget").value(false));

        // Other user forbidden -> 403
        mockMvc.perform(get("/api/v1/itineraries/{id}/budget", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + otherToken))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));
        mockMvc.perform(put("/api/v1/itineraries/{id}/budget", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + otherToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(budgetPayload))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));

        // Add accommodation item (300.00)
        String stayItem = """
                {
                  "category": "ACCOMMODATION",
                  "description": "Harenna Forest Lodge",
                  "amount": 300.00,
                  "incurredDate": "2027-02-11"
                }
                """;
        MvcResult itemResult = mockMvc.perform(post("/api/v1/itineraries/{id}/budget/items", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(stayItem))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.allocatedAmount").value(300.00))
                .andExpect(jsonPath("$.data.remainingAmount").value(200.00))
                .andExpect(jsonPath("$.data.overBudget").value(false))
                .andExpect(jsonPath("$.data.totalsByCategory.ACCOMMODATION").value(300.00))
                .andReturn();
        String stayItemId = JsonPath.read(itemResult.getResponse().getContentAsString(), "$.data.items[0].id");

        // Add transport item exceeding budget (250.00 -> total 550.00 -> overBudget true)
        String transportItem = """
                {
                  "category": "TRANSPORT",
                  "description": "4x4 vehicle rental",
                  "amount": 250.00,
                  "currency": "USD"
                }
                """;
        mockMvc.perform(post("/api/v1/itineraries/{id}/budget/items", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(transportItem))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.allocatedAmount").value(550.00))
                .andExpect(jsonPath("$.data.remainingAmount").value(-50.00))
                .andExpect(jsonPath("$.data.overBudget").value(true));

        // Mismatched item currency -> 422
        String mismatchedItem = """
                {
                  "category": "FOOD",
                  "description": "Local lunch",
                  "amount": 500.00,
                  "currency": "ETB"
                }
                """;
        mockMvc.perform(post("/api/v1/itineraries/{id}/budget/items", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mismatchedItem))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.errorCode").value("BUSINESS_RULE_VIOLATION"));

        // Changing budget currency while items exist -> 422
        mockMvc.perform(put("/api/v1/itineraries/{id}/budget", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"currency\":\"ETB\",\"totalBudget\":50000.00}"))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.errorCode").value("BUSINESS_RULE_VIOLATION"));

        // Update item amount down -> no longer overBudget
        String updateStay = """
                {
                  "category": "ACCOMMODATION",
                  "description": "Harenna Forest Lodge (discounted)",
                  "amount": 200.00,
                  "currency": "USD"
                }
                """;
        mockMvc.perform(put("/api/v1/itineraries/{id}/budget/items/{itemId}", itineraryId, stayItemId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateStay))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.allocatedAmount").value(450.00))
                .andExpect(jsonPath("$.data.remainingAmount").value(50.00))
                .andExpect(jsonPath("$.data.overBudget").value(false));

        // Delete item
        mockMvc.perform(delete("/api/v1/itineraries/{id}/budget/items/{itemId}", itineraryId, stayItemId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.items.length()").value(1))
                .andExpect(jsonPath("$.data.allocatedAmount").value(250.00));

        // Delete entire budget -> subsequent GET returns 404
        mockMvc.perform(delete("/api/v1/itineraries/{id}/budget", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isOk());
        mockMvc.perform(get("/api/v1/itineraries/{id}/budget", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        // Validation error for negative amount -> 400
        mockMvc.perform(put("/api/v1/itineraries/{id}/budget", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"totalBudget\":-5.00}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // OpenAPI docs include itinerary, days, and budget paths
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/api/v1/itineraries'].post").exists())
                .andExpect(jsonPath("$.paths['/api/v1/itineraries/{itineraryId}/days'].post").exists())
                .andExpect(jsonPath("$.paths['/api/v1/itineraries/{itineraryId}/budget'].put").exists())
                .andExpect(jsonPath("$.paths['/api/v1/itineraries/{itineraryId}/budget/items'].post").exists());
    }
}
