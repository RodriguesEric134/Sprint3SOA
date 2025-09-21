package com.fiap.sprint.service.impl;

import com.fiap.sprint.dto.request.ReportRequest;
import com.fiap.sprint.dto.response.ReportResponse;
import com.fiap.sprint.entity.Incident;
import com.fiap.sprint.entity.Site;
import com.fiap.sprint.exception.ResourceNotFoundException;
import com.fiap.sprint.repository.IncidentRepository;
import com.fiap.sprint.repository.SiteRepository;
import com.fiap.sprint.service.ReportService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {

    private final SiteRepository siteRepository;
    private final IncidentRepository incidentRepository;

    public ReportServiceImpl(SiteRepository siteRepository,
                             IncidentRepository incidentRepository) {
        this.siteRepository = siteRepository;
        this.incidentRepository = incidentRepository;
    }

    @Override
    @Transactional
    public ReportResponse createReport(ReportRequest request) {
        String domain = normalizeDomain(request.domain());

        // cria ou reaproveita o Site pelo domínio
        Site site = siteRepository.findByDomainIgnoreCase(domain)
                .orElseGet(() -> {
                    Site s = new Site();
                    s.setDomain(domain);
                    return siteRepository.save(s);
                });

        // cria Incident vinculado ao Site
        Incident inc = new Incident();
        inc.setDescricao(request.descricao());
        inc.setEmailContato(request.emailContato());
        inc.setSite(site);

        Incident saved = incidentRepository.save(inc);

        return new ReportResponse(
                saved.getId(),
                site.getDomain(),
                saved.getDescricao(),
                saved.getEmailContato(),
                site.getId(),
                saved.getCreatedAt()
        );
    }

    @Override
    public ReportResponse getById(Long id) {
        Incident inc = incidentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Denúncia não encontrada: id=" + id));

        return new ReportResponse(
                inc.getId(),
                inc.getSite().getDomain(),
                inc.getDescricao(),
                inc.getEmailContato(),
                inc.getSite().getId(),
                inc.getCreatedAt()
        );
    }

    @Override
    public List<ReportResponse> list(String domainFilter) {
        if (domainFilter != null && !domainFilter.isBlank()) {
            String domain = normalizeDomain(domainFilter);
            return siteRepository.findByDomainIgnoreCase(domain)
                    .map(site -> incidentRepository.findBySiteId(site.getId()).stream()
                            .map(this::toResponse)
                            .toList())
                    .orElse(List.of());
        }
        return incidentRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    private ReportResponse toResponse(Incident inc) {
        return new ReportResponse(
                inc.getId(),
                inc.getSite().getDomain(),
                inc.getDescricao(),
                inc.getEmailContato(),
                inc.getSite().getId(),
                inc.getCreatedAt()
        );
    }

    /** Normaliza domínio para canônico (sem protocolo, sem www, minúsculo). */
    private String normalizeDomain(String domain) {
        if (domain == null) return "";
        String d = domain.trim().toLowerCase();
        if (d.startsWith("http://"))  d = d.substring(7);
        if (d.startsWith("https://")) d = d.substring(8);
        if (d.startsWith("www."))     d = d.substring(4);
        int slash = d.indexOf('/');
        if (slash > 0) d = d.substring(0, slash);
        return d;
    }
}
