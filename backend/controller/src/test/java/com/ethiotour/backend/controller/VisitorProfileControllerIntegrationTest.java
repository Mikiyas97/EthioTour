package com.ethiotour.backend.controller;

import com.ethiotour.backend.domain.enums.AccountStatus;
import com.ethiotour.backend.domain.model.User;
import com.ethiotour.backend.service.repository.UserRepository;
import com.ethiotour.backend.security.JwtTokenProvider;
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

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class VisitorProfileControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Test
    void profileGetInitializesDefaultsAndPutUpdatesOwnedProfile() throws Exception {
        User owner = userRepository.save(User.registerVisitor(
                "profile.owner@example.com",
                passwordEncoder.encode("Password123"),
                "Dawit Mekonnen"
        ));
        String token = jwtTokenProvider.generateAccessToken(owner);

        // Unauthenticated -> 401
        mockMvc.perform(get("/api/v1/profile"))
                .andExpect(status().isUnauthorized());

        // First GET auto-initializes defaults
        mockMvc.perform(get("/api/v1/profile")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.userId").value(owner.getId().toString()))
                .andExpect(jsonPath("$.data.displayName").value("Dawit Mekonnen"))
                .andExpect(jsonPath("$.data.preferredCurrency").value("USD"))
                .andExpect(jsonPath("$.data.passwordHash").doesNotExist());

        // PUT updates profile strictly for authenticated owner (ignores client userId/role tampering)
        String updatePayload = """
                {
                  "userId": "00000000-0000-0000-0000-000000000000",
                  "role": "ADMIN",
                  "displayName": "Dawit M.",
                  "phone": "+251911000000",
                  "country": "Ethiopia",
                  "bio": "Lalibela and Simien Mountains enthusiast"
                }
                """;

        mockMvc.perform(put("/api/v1/profile")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatePayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.userId").value(owner.getId().toString()))
                .andExpect(jsonPath("$.data.role").value("VISITOR"))
                .andExpect(jsonPath("$.data.displayName").value("Dawit M."))
                .andExpect(jsonPath("$.data.phone").value("+251911000000"))
                .andExpect(jsonPath("$.data.country").value("Ethiopia"));

        mockMvc.perform(put("/api/v1/profile")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"displayName\":\" \"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));
    }

    @Test
    void preferencesPatchUpdatesCurrencyStyleInterestsAndRejectsUnsupportedCurrency() throws Exception {
        User owner = userRepository.save(User.registerVisitor(
                "prefs.owner@example.com",
                passwordEncoder.encode("Password123"),
                "Tigist Lemma"
        ));
        String token = jwtTokenProvider.generateAccessToken(owner);

        String validPrefs = """
                {
                  "preferredCurrency": "ETB",
                  "travelStyle": "ADVENTURE",
                  "travelInterests": ["Lalibela", "Trekking", "Lalibela"]
                }
                """;

        mockMvc.perform(patch("/api/v1/profile/preferences")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validPrefs))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.preferredCurrency").value("ETB"))
                .andExpect(jsonPath("$.data.travelStyle").value("ADVENTURE"))
                .andExpect(jsonPath("$.data.travelInterests.length()").value(2));

        mockMvc.perform(get("/api/v1/profile")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.preferredCurrency").value("ETB"))
                .andExpect(jsonPath("$.data.travelStyle").value("ADVENTURE"));

        mockMvc.perform(patch("/api/v1/profile/preferences")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"preferredCurrency\":\"EUR\",\"travelStyle\":\"ADVENTURE\",\"travelInterests\":[]}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void statusDeactivationAppliesOnlyToCallerAndRevokesRefreshTokens() throws Exception {
        User caller = userRepository.save(User.registerVisitor(
                "self.deactivate@example.com",
                passwordEncoder.encode("Password123"),
                "Caller User"
        ));
        User bystander = userRepository.save(User.registerVisitor(
                "bystander@example.com",
                passwordEncoder.encode("Password123"),
                "Bystander User"
        ));

        MvcResult loginResult = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"self.deactivate@example.com\",\"password\":\"Password123\"}"))
                .andExpect(status().isOk())
                .andReturn();

        String accessToken = JsonPath.read(loginResult.getResponse().getContentAsString(), "$.data.accessToken");
        String refreshToken = JsonPath.read(loginResult.getResponse().getContentAsString(), "$.data.refreshToken");

        // Attempt to tamper with target userId in body/query/header; only caller is deactivated
        String payload = "{\"status\":\"DEACTIVATED\",\"userId\":\"" + bystander.getId() + "\"}";
        mockMvc.perform(patch("/api/v1/profile/status?userId=" + bystander.getId())
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                        .header("X-User-Id", bystander.getId().toString())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(caller.getId().toString()))
                .andExpect(jsonPath("$.data.status").value("DEACTIVATED"));

        assertThat(userRepository.findById(bystander.getId()).orElseThrow().getStatus())
                .isEqualTo(AccountStatus.ACTIVE);

        mockMvc.perform(get("/api/v1/profile")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"refreshToken\":\"" + refreshToken + "\"}"))
                .andExpect(status().isUnauthorized());
    }
}
