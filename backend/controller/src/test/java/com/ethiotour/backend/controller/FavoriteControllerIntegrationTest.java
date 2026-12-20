package com.ethiotour.backend.controller;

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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class FavoriteControllerIntegrationTest {

    private static final String LALIBELA_DESTINATION_ID = "00000000-0000-0000-0001-000000000010";
    private static final String COFFEE_EXPERIENCE_ID = "00000000-0000-0000-0002-000000000001";
    private static final String MISSING_CONTENT_ID = "00000000-0000-0000-9999-000000000001";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Test
    void favoritesEndpointsRequireAuthentication() throws Exception {
        mockMvc.perform(get("/api/v1/favorites"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.errorCode").value("UNAUTHORIZED"));

        mockMvc.perform(post("/api/v1/favorites")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"contentType\":\"DESTINATION\",\"contentId\":\"" + LALIBELA_DESTINATION_ID + "\"}"))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(delete("/api/v1/favorites/" + LALIBELA_DESTINATION_ID))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void createListAndDeleteFavoritesEnforcesValidationDuplicatesAndOwnership() throws Exception {
        User owner = userRepository.save(User.registerVisitor(
                "fav.owner@example.com",
                passwordEncoder.encode("Password123"),
                "Favorite Owner"
        ));
        User otherUser = userRepository.save(User.registerVisitor(
                "fav.other@example.com",
                passwordEncoder.encode("Password123"),
                "Other Visitor"
        ));

        String ownerToken = jwtTokenProvider.generateAccessToken(owner);
        String otherToken = jwtTokenProvider.generateAccessToken(otherUser);

        // Unsupported contentType -> 400
        mockMvc.perform(post("/api/v1/favorites")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"contentType\":\"EVENT_FESTIVAL\",\"contentId\":\"" + LALIBELA_DESTINATION_ID + "\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));

        // Non-existent target -> 404
        mockMvc.perform(post("/api/v1/favorites")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"contentType\":\"DESTINATION\",\"contentId\":\"" + MISSING_CONTENT_ID + "\"}"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));

        // Create destination favorite -> 201
        MvcResult destinationCreate = mockMvc.perform(post("/api/v1/favorites")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"contentType\":\"DESTINATION\",\"contentId\":\"" + LALIBELA_DESTINATION_ID + "\",\"notes\":\"Must see\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.contentType").value("DESTINATION"))
                .andExpect(jsonPath("$.data.contentId").value(LALIBELA_DESTINATION_ID))
                .andExpect(jsonPath("$.data.notes").value("Must see"))
                .andExpect(jsonPath("$.data.item.slug").value("lalibela-rock-hewn-churches"))
                .andExpect(jsonPath("$.data.item.region").value("Amhara"))
                .andReturn();

        String destinationFavoriteId = JsonPath.read(destinationCreate.getResponse().getContentAsString(), "$.data.id");

        // Duplicate destination favorite for same visitor -> 409
        mockMvc.perform(post("/api/v1/favorites")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"contentType\":\"DESTINATION\",\"contentId\":\"" + LALIBELA_DESTINATION_ID + "\"}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.errorCode").value("CONFLICT"));

        // Create experience favorite -> 201
        mockMvc.perform(post("/api/v1/favorites")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"contentType\":\"EXPERIENCE\",\"contentId\":\"" + COFFEE_EXPERIENCE_ID + "\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.item.slug").value("addis-coffee-ceremony-tour"));

        // Paginated GET returns both enriched items for owner and empty for otherUser
        mockMvc.perform(get("/api/v1/favorites")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken)
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(2))
                .andExpect(jsonPath("$.data.content.length()").value(2))
                .andExpect(jsonPath("$.data.content[0].item.name").isNotEmpty())
                .andExpect(jsonPath("$.data.content[1].item.name").isNotEmpty());

        mockMvc.perform(get("/api/v1/favorites")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + otherToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(0));

        // Cross-user delete -> 403
        mockMvc.perform(delete("/api/v1/favorites/" + destinationFavoriteId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + otherToken))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.errorCode").value("FORBIDDEN"));

        // Owner delete -> 200 and subsequent delete -> 404
        mockMvc.perform(delete("/api/v1/favorites/" + destinationFavoriteId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        mockMvc.perform(delete("/api/v1/favorites/" + destinationFavoriteId)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + ownerToken))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }
}
