package com.ethiotour.backend.config;

import com.ethiotour.backend.service.ImageStorageService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory {@link ImageStorageService} stub for automated tests without external Supabase calls.
 */
@Configuration
@Profile("test")
public class TestImageStorageConfig {

    public record StoredObject(byte[] content, String contentType) {
    }

    private final Map<String, StoredObject> stored = new ConcurrentHashMap<>();

    @Bean
    public ImageStorageService imageStorageService() {
        return (content, objectPath, contentType) -> {
            stored.put(objectPath, new StoredObject(content, contentType));
            return "https://test.supabase.co/storage/v1/object/public/ethiotour-images/" + objectPath;
        };
    }

    public StoredObject getStored(String fileName) {
        return stored.get(fileName);
    }
}
