package com.ethiotour.backend;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Enforces package- and module-level dependency boundaries across Domain, Service, Repository, and Controller layers.
 */
class ArchitectureDependencyTest {

    private static final Path BACKEND_ROOT = resolveBackendRoot();

    @Test
    void domainHasNoFrameworkOrOuterLayerDependencies() throws IOException {
        assertPackageDoesNotImport("domain", "domain", List.of(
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
        ), List.of());
    }

    @Test
    void serviceDoesNotDependOnPresentationRepositoryImplsOrPersistence() throws IOException {
        assertPackageDoesNotImport("service", "service", List.of(
                "com.ethiotour.backend.controller",
                "com.ethiotour.backend.repository",
                "com.ethiotour.backend.dto",
                "com.ethiotour.backend.security",
                "com.ethiotour.backend.exception",
                "org.springframework.web",
                "jakarta.servlet",
                "jakarta.persistence"
        ), List.of());
    }

    @Test
    void repositoryDoesNotDependOnControllerDtoOrServiceImplementations() throws IOException {
        assertPackageDoesNotImport("repository", "repository", List.of(
                "com.ethiotour.backend.controller",
                "com.ethiotour.backend.service",
                "com.ethiotour.backend.dto",
                "com.ethiotour.backend.security",
                "com.ethiotour.backend.config",
                "com.ethiotour.backend.exception"
        ), List.of("com.ethiotour.backend.service.repository."));
    }

    @Test
    void controllerDoesNotDependOnRepositoryOrPersistence() throws IOException {
        assertPackageDoesNotImport("controller", "controller", List.of(
                "com.ethiotour.backend.repository",
                "jakarta.persistence"
        ), List.of());
    }

    @Test
    void securityDoesNotDependOnController() throws IOException {
        assertPackageDoesNotImport("controller", "security", List.of(
                "com.ethiotour.backend.controller"
        ), List.of());
    }

    private static Path resolveBackendRoot() {
        Path cwd = Path.of("").toAbsolutePath();
        if (Files.isDirectory(cwd.resolve("domain")) && Files.isDirectory(cwd.resolve("controller"))) {
            return cwd;
        }
        Path parent = cwd.getParent();
        if (parent != null && Files.isDirectory(parent.resolve("domain"))) {
            return parent;
        }
        return cwd;
    }

    private void assertPackageDoesNotImport(
            String moduleName,
            String subPackage,
            List<String> forbiddenPrefixes,
            List<String> allowedPrefixes
    ) throws IOException {
        Path packageDir = BACKEND_ROOT.resolve(moduleName)
                .resolve(Path.of("src", "main", "java", "com", "ethiotour", "backend", subPackage));
        assertThat(packageDir).isDirectory();

        try (Stream<Path> files = Files.walk(packageDir)) {
            List<Path> javaFiles = files.filter(p -> p.toString().endsWith(".java")).toList();
            assertThat(javaFiles).isNotEmpty();

            for (Path file : javaFiles) {
                List<String> lines = Files.readAllLines(file);
                for (String line : lines) {
                    String trimmed = line.trim();
                    if (trimmed.startsWith("import ")) {
                        boolean explicitlyAllowed = allowedPrefixes.stream()
                                .anyMatch(allowed -> trimmed.startsWith("import " + allowed));
                        if (explicitlyAllowed) {
                            continue;
                        }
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
