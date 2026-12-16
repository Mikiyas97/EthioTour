package com.ethiotour.backend.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Externalized filesystem directory for uploaded and served tourism images.
 */
@ConfigurationProperties(prefix = "app.storage")
public record StorageProperties(String uploadDir) {

    public Path resolveUploadPath() {
        if (uploadDir != null && !uploadDir.isBlank()) {
            return Path.of(uploadDir.trim()).toAbsolutePath().normalize();
        }
        // When run from backend/controller, point to ../uploads/images so files stay in backend/uploads/images
        if (!Files.isDirectory(Path.of("controller")) && Files.isDirectory(Path.of("../controller"))) {
            return Path.of("../uploads/images").toAbsolutePath().normalize();
        }
        return Path.of("uploads/images").toAbsolutePath().normalize();
    }
}
