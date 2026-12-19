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
class ItineraryDayControllerIntegrationTest {

    private static final String LALIBELA_ID = "00000000-0000-0000-0001-000000000010";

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
                "days.owner." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Days Owner"
        ));
        User other = userRepository.save(User.registerVisitor(
                "days.other." + suffix + "@example.com",
                passwordEncoder.encode("Password123"),
                "Days Other"
        ));
        ownerToken = jwtTokenProvider.generateAccessToken(owner);
        otherToken = jwtTokenProvider.generateAccessToken(other);

        String createItinerary = """
                {
                  "title": "Gondar & Lalibela",
                  "startDate": "2027-01-18",
                  "endDate": "2027-01-21",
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
    void managesDaysWithOrderingDateValidationUniquenessAndOwnership() throws Exception {
        // Add Day 2 with valid seeded destinationId
        String day2Payload = """
                {
                  "dayNumber": 2,
                  "dayDate": "2027-01-19",
                  "title": "Timkat Celebration",
                  "location": "Gondar",
                  "notes": "Arrive early at Fasilides Bath",
                  "destinationId": "%s"
                }
                """.formatted(LALIBELA_ID);

        MvcResult day2Result = mockMvc.perform(post("/api/v1/itineraries/{id}/days", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(day2Payload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.dayNumber").value(2))
                .andExpect(jsonPath("$.data.destinationId").value(LALIBELA_ID))
                .andReturn();
        String day2Id = JsonPath.read(day2Result.getResponse().getContentAsString(), "$.data.id");

        // Add Day 1
        String day1Payload = """
                {
                  "dayNumber": 1,
                  "dayDate": "2027-01-18",
                  "title": "Arrival in Gondar",
                  "location": "Gondar"
                }
                """;
        mockMvc.perform(post("/api/v1/itineraries/{id}/days", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(day1Payload))
                .andExpect(status().isCreated());

        // List returns days sorted by dayNumber ascending
        mockMvc.perform(get("/api/v1/itineraries/{id}/days", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.length()").value(2))
                .andExpect(jsonPath("$.data[0].dayNumber").value(1))
                .andExpect(jsonPath("$.data[1].dayNumber").value(2));

        // Duplicate day number -> 409
        String dupNumber = """
                {
                  "dayNumber": 1,
                  "dayDate": "2027-01-20",
                  "title": "Duplicate Number"
                }
                """;
        mockMvc.perform(post("/api/v1/itineraries/{id}/days", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(dupNumber))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

        // Duplicate date -> 409
        String dupDate = """
                {
                  "dayNumber": 3,
                  "dayDate": "2027-01-19",
                  "title": "Duplicate Date"
                }
                """;
        mockMvc.perform(post("/api/v1/itineraries/{id}/days", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(dupDate))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

        // Out-of-range date -> 400
        String outOfRangeDate = """
                {
                  "dayNumber": 3,
                  "dayDate": "2027-01-25",
                  "title": "Too Late"
                }
                """;
        mockMvc.perform(post("/api/v1/itineraries/{id}/days", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(outOfRangeDate))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // Unknown destination -> 404
        String badDest = """
                {
                  "dayNumber": 3,
                  "dayDate": "2027-01-20",
                  "title": "Bad Destination",
                  "destinationId": "00000000-0000-0000-0099-000000000999"
                }
                """;
        mockMvc.perform(post("/api/v1/itineraries/{id}/days", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(badDest))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        // Shrinking parent itinerary dates conflicts with existing day -> 422
        String shrinkParent = """
                {
                  "title": "Gondar & Lalibela",
                  "startDate": "2027-01-18",
                  "endDate": "2027-01-18",
                  "preferredCurrency": "USD"
                }
                """;
        mockMvc.perform(put("/api/v1/itineraries/{id}", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(shrinkParent))
                .andExpect(status().isUnprocessableContent())
                .andExpect(jsonPath("$.errorCode").value("BUSINESS_RULE_VIOLATION"));

        // Other user forbidden from accessing or mutating days
        mockMvc.perform(get("/api/v1/itineraries/{id}/days", itineraryId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + otherToken))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));
        mockMvc.perform(delete("/api/v1/itineraries/{id}/days/{dayId}", itineraryId, day2Id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + otherToken))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));

        // Owner updates and deletes Day 2
        String updateDay2 = """
                {
                  "dayNumber": 2,
                  "dayDate": "2027-01-19",
                  "title": "Updated Timkat Day",
                  "location": "Fasilides Bath",
                  "notes": "Updated notes"
                }
                """;
        mockMvc.perform(put("/api/v1/itineraries/{id}/days/{dayId}", itineraryId, day2Id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateDay2))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.title").value("Updated Timkat Day"));

        mockMvc.perform(delete("/api/v1/itineraries/{id}/days/{dayId}", itineraryId, day2Id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/v1/itineraries/{id}/days/{dayId}", itineraryId, day2Id)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }
}
