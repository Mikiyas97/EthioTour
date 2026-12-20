package com.ethiotour.backend.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Supabase project URL, server-side secret key, and Storage bucket settings.
 */
@ConfigurationProperties(prefix = "app.supabase")
public record SupabaseProperties(String url, String serviceKey, String storageBucket) {

    public String normalizedUrl() {
        return url == null ? "" : url.trim().replaceAll("/+$", "");
    }

    public String resolvedBucket() {
        return (storageBucket == null || storageBucket.isBlank()) ? "ethiotour-images" : storageBucket.trim();
    }
}
