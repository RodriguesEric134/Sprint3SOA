package com.fiap.sprint.repository;

import com.fiap.sprint.domain.enums.SiteStatus;
import com.fiap.sprint.entity.Site;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SiteRepository extends JpaRepository<Site, Long> {

    Optional<Site> findByDomainIgnoreCase(String domain);

    boolean existsByDomainIgnoreCase(String domain);

    List<Site> findByStatus(SiteStatus status);
}
