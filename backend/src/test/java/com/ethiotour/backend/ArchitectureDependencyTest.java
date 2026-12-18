package com.ethiotour.backend;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Enforces package-level dependency boundaries across Presentation, Business, and Domain layers.
 */
class ArchitectureDependencyTest {

    private static final Path MAIN_JAVA = Path.of("src", "main", "java", "com", "ethiotour", "backend");

    @Test
    void domainHasNoFrameworkOrOuterLayerDependencies() throws IOException {
        assertPackageDoesNotImport("domain", List.of(
                "com.ethiotour.backend.controller",
                "com.ethiotour.backend.service",
                "com.ethiotour.backend.repository",
                "com.ethiotour.backend.dto",
                "com.ethiotour.backend.config",
                "com.ethiotour.backend.security",
                "com.ethiotour.backend.exception",
                "org.springframework",
                "jakarta.persistence",
                "jakarta.servlet"
        ));
    }

    @Test
    void serviceDoesNotDependOnPresentationOrServletApis() throws IOException {
        assertPackageDoesNotImport("service", List.of(
                "com.ethiotour.backend.controller",
                "com.ethiotour.backend.dto",
                "com.ethiotour.backend.security",
                "com.ethiotour.backend.exception",
                "org.springframework.web",
                "jakarta.servlet",
                "jakarta.persistence"
        ));
    }

    @Test
    void repositoryDoesNotDependOnControllerOrService() throws IOException {
        assertPackageDoesNotImport("repository", List.of(
                "com.ethiotour.backend.controller",
                "com.ethiotour.backend.service",
                "com.ethiotour.backend.dto"
        ));
    }

    @Test
    void controllerDoesNotDependOnRepositoryOrPersistence() throws IOException {
        assertPackageDoesNotImport("controller", List.of(
                "com.ethiotour.backend.repository",
                "jakarta.persistence"
        ));
    }

    @Test
    void securityDoesNotDependOnController() throws IOException {
        assertPackageDoesNotImport("security", List.of(
                "com.ethiotour.backend.controller"
        ));
    }

    private void assertPackageDoesNotImport(String subPackage, List<String> forbiddenPrefixes) throws IOException {
        Path packageDir = MAIN_JAVA.resolve(subPackage);
        assertThat(packageDir).isDirectory();

        try (Stream<Path> files = Files.walk(packageDir)) {
            List<Path> javaFiles = files.filter(p -> p.toString().endsWith(".java")).toList();
            assertThat(javaFiles).isNotEmpty();

            for (Path file : javaFiles) {
                List<String> lines = Files.readAllLines(file);
                for (String line : lines) {
                    String trimmed = line.trim();
                    if (trimmed.startsWith("import ")) {
                        for (String forbidden : forbiddenPrefixes) {
                            assertThat(trimmed)
                                    .withFailMessage("File %s violates architecture boundary by importing %s", file, forbidden)
                                    .doesNotContain("import " + forbidden);
                        }
                    }
                }
            }
        }
    }
}
