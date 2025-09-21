package com.fiap.sprint.service.impl;

import com.fiap.sprint.domain.enums.SiteStatus;
import com.fiap.sprint.dto.request.ReviewRequest;
import com.fiap.sprint.dto.response.SiteResponse;
import com.fiap.sprint.entity.Site;
import com.fiap.sprint.entity.RiskScore;
import com.fiap.sprint.exception.ResourceNotFoundException;
import com.fiap.sprint.repository.RiskScoreRepository;
import com.fiap.sprint.repository.SiteRepository;
import com.fiap.sprint.service.SiteService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class SiteServiceImpl implements SiteService {

    private final SiteRepository siteRepository;
    private final RiskScoreRepository riskScoreRepository;

    public SiteServiceImpl(SiteRepository siteRepository,
                           RiskScoreRepository riskScoreRepository) {
        this.siteRepository = siteRepository;
        this.riskScoreRepository = riskScoreRepository;
    }

    @Override
    public List<SiteResponse> findPendingSites() {
        return siteRepository.findByStatus(SiteStatus.PENDENTE).stream()
                .map(this::toResponseWithLatestScore)
                .toList();
    }

    @Override
    @Transactional
    public SiteResponse reviewSite(Long id, ReviewRequest request) {
        Site site = siteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Site não encontrado: id=" + id));

        site.setStatus(request.status());
        site.setUpdatedAt(Instant.now());

        Site saved = siteRepository.save(site);
        return toResponseWithLatestScore(saved);
    }

    private SiteResponse toResponseWithLatestScore(Site site) {
        Optional<RiskScore> latest = riskScoreRepository.findTop1BySiteIdOrderByCalculatedAtDesc(site.getId());
        Integer score = latest.map(RiskScore::getScore).orElse(null);

        return new SiteResponse(
                site.getId(),
                site.getDomain(),
                site.getStatus(),
                score,
                site.getCreatedAt(),
                site.getUpdatedAt()
        );
    }
}
