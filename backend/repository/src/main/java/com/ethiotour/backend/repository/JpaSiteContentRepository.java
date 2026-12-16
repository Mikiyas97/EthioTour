package com.ethiotour.backend.repository;

import com.ethiotour.backend.domain.model.SiteContent;
import com.ethiotour.backend.repository.entity.SiteContentEntity;
import com.ethiotour.backend.repository.jpa.SiteContentJpaRepository;
import com.ethiotour.backend.service.repository.SiteContentRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaSiteContentRepository implements SiteContentRepository {

    private final SiteContentJpaRepository siteContentJpaRepository;

    public JpaSiteContentRepository(SiteContentJpaRepository siteContentJpaRepository) {
        this.siteContentJpaRepository = siteContentJpaRepository;
    }

    @Override
    public Optional<SiteContent> findCurrent() {
        return siteContentJpaRepository.findFirstByOrderByUpdatedAtDesc().map(SiteContentEntity::toDomain);
    }

    @Override
    public SiteContent save(SiteContent content) {
        return siteContentJpaRepository.save(SiteContentEntity.fromDomain(content)).toDomain();
    }
}
