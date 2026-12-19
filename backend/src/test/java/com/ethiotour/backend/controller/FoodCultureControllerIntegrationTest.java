package com.ethiotour.backend.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class FoodCultureControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listFoodCultureIsPubliclyAccessiblePaginatedAndFilterable() throws Exception {
        mockMvc.perform(get("/api/v1/food-culture")
                        .param("page", "0")
                        .param("size", "2")
                        .param("sort", "name,asc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.content.length()").value(2))
                .andExpect(jsonPath("$.data.totalElements").value(4))
                .andExpect(jsonPath("$.data.content[0].slug").value("injera-and-doro-wat"));

        mockMvc.perform(get("/api/v1/food-culture")
                        .param("category", "cuisine")
                        .param("region", "central ethiopia"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("gurage-kitfo-and-kocho"));

        mockMvc.perform(get("/api/v1/food-culture")
                        .param("q", "honey"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.totalElements").value(1))
                .andExpect(jsonPath("$.data.content[0].slug").value("tej-honey-wine"));
    }

    @Test
    void getFoodCultureByIdOrSlugReturnsDetailsAnd404WhenMissing() throws Exception {
        mockMvc.perform(get("/api/v1/food-culture/buna-coffee-ceremony"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value("00000000-0000-0000-0005-000000000002"))
                .andExpect(jsonPath("$.data.itemType").value("Tradition"));

        mockMvc.perform(get("/api/v1/food-culture/00000000-0000-0000-0005-000000000001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.slug").value("injera-and-doro-wat"));

        mockMvc.perform(get("/api/v1/food-culture/non-existent-dish"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"));
    }
}
