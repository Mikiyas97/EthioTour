package com.ethiotour.backend.repository.jpa;

import com.ethiotour.backend.repository.entity.SiteContentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SiteContentJpaRepository extends JpaRepository<SiteContentEntity, UUID> {

    Optional<SiteContentEntity> findFirstByOrderByUpdatedAtDesc();
}
