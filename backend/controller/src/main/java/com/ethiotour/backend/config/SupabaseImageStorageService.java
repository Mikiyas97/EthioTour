package com.ethiotour.backend.config;

import com.ethiotour.backend.service.ImageStorageService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * Uploads tourism images directly to a public Supabase Storage bucket via the Storage REST API.
 */
@Service
@Profile("!test")
public class SupabaseImageStorageService implements ImageStorageService {

    private final SupabaseProperties supabaseProperties;
    private final HttpClient httpClient;

    public SupabaseImageStorageService(SupabaseProperties supabaseProperties) {
        this.supabaseProperties = supabaseProperties;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    @Override
    public String uploadImage(byte[] content, String objectPath, String contentType) {
        String baseUrl = supabaseProperties.normalizedUrl();
        String serviceKey = supabaseProperties.serviceKey() == null ? "" : supabaseProperties.serviceKey().trim();
        if (baseUrl.isEmpty() || serviceKey.isEmpty()) {
            throw new IllegalStateException("Supabase Storage is not configured (set SUPABASE_URL and SUPABASE_SERVICE_KEY)");
        }

        String bucket = supabaseProperties.resolvedBucket();
        String cleanPath = objectPath.replaceAll("^/+", "");
        String uploadEndpoint = baseUrl + "/storage/v1/object/" + bucket + "/" + cleanPath;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(uploadEndpoint))
                .timeout(Duration.ofSeconds(20))
                .header("Authorization", "Bearer " + serviceKey)
                .header("apikey", serviceKey)
                .header("Content-Type", contentType)
                .header("x-upsert", "true")
                .POST(HttpRequest.BodyPublishers.ofByteArray(content))
                .build();

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                throw new IllegalStateException("Supabase Storage upload failed (" + response.statusCode() + "): " + response.body());
            }
            return baseUrl + "/storage/v1/object/public/" + bucket + "/" + cleanPath;
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Supabase Storage upload interrupted", ex);
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to upload image to Supabase Storage", ex);
        }
    }
}
