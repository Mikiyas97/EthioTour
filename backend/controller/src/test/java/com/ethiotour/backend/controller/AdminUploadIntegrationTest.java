package com.ethiotour.backend.controller;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.nio.file.Path;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AdminUploadIntegrationTest {

    @TempDir
    static Path tempUploadDir;

    @DynamicPropertySource
    static void overrideStorageDir(DynamicPropertyRegistry registry) {
        registry.add("app.storage.upload-dir", () -> tempUploadDir.toString());
    }

    @Autowired
    private MockMvc mockMvc;

    @Test
    void adminCanUploadAndServeImageWhileInvalidOrUnauthorizedRequestsFail() throws Exception {
        byte[] validJpeg = new byte[]{(byte) 0xFF, (byte) 0xD8, (byte) 0xFF, (byte) 0xE0, 0, 16, 'J', 'F', 'I', 'F', 0, 1};
        MockMultipartFile imageFile = new MockMultipartFile("file", "photo.jpg", MediaType.IMAGE_JPEG_VALUE, validJpeg);

        // Unauthenticated -> 401
        mockMvc.perform(multipart("/api/v1/admin/uploads/images").file(imageFile))
                .andExpect(status().isUnauthorized());

        // Visitor -> 403
        String visitorToken = login("traveler@ethiotour.demo", "demo123");
        mockMvc.perform(multipart("/api/v1/admin/uploads/images")
                        .file(imageFile)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + visitorToken))
                .andExpect(status().isForbidden());

        // Admin -> 201 and publicly served via /uploads/images/...
        String adminToken = login("admin@ethiotour.demo", "admin123");
        MvcResult uploaded = mockMvc.perform(multipart("/api/v1/admin/uploads/images")
                        .file(imageFile)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.url").isNotEmpty())
                .andReturn();

        String url = JsonPath.read(uploaded.getResponse().getContentAsString(), "$.data.url");
        mockMvc.perform(get(url))
                .andExpect(status().isOk())
                .andExpect(content().bytes(validJpeg));

        // Disguised non-image payload -> 400
        MockMultipartFile badFile = new MockMultipartFile("file", "evil.jpg", MediaType.IMAGE_JPEG_VALUE, "not-a-jpeg-file".getBytes());
        mockMvc.perform(multipart("/api/v1/admin/uploads/images")
                        .file(badFile)
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminToken))
                .andExpect(status().isBadRequest());
    }

    private String login(String email, String password) throws Exception {
        MvcResult res = mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"" + email + "\",\"password\":\"" + password + "\"}"))
                .andExpect(status().isOk())
                .andReturn();
        return JsonPath.read(res.getResponse().getContentAsString(), "$.data.accessToken");
    }
}
