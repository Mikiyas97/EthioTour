package com.ethiotour.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Serves uploaded and catalog images directly from the backend uploads directory.
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    private final StorageProperties storageProperties;

    public WebMvcConfig(StorageProperties storageProperties) {
        this.storageProperties = storageProperties;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path uploadDir = storageProperties.resolveUploadPath();
        try {
            Files.createDirectories(uploadDir);
        } catch (IOException ex) {
            throw new IllegalStateException("Could not initialize image upload directory: " + uploadDir, ex);
        }
        String location = uploadDir.toUri().toString();
        registry.addResourceHandler("/uploads/images/**", "/images/**")
                .addResourceLocations(location, "classpath:/static/images/");
    }
}
