package com.fiap.sprint.service.impl;

import com.fiap.sprint.domain.enums.BlockRuleStatus;
import com.fiap.sprint.dto.response.BlockRuleResponse;
import com.fiap.sprint.entity.BlockRule;
import com.fiap.sprint.exception.ResourceNotFoundException;
import com.fiap.sprint.repository.BlockRuleRepository;
import com.fiap.sprint.service.BlockRuleService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BlockRuleServiceImpl implements BlockRuleService {

    private final BlockRuleRepository blockRuleRepository;

    public BlockRuleServiceImpl(BlockRuleRepository blockRuleRepository) {
        this.blockRuleRepository = blockRuleRepository;
    }

    @Override
    public List<BlockRuleResponse> findAllActive() {
        LocalDate today = LocalDate.now();
        return blockRuleRepository
                .findAllByStatusAndDataExpiracaoAfter(BlockRuleStatus.ATIVO, today)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public BlockRuleResponse findByDomain(String domain) {
        String d = normalizeDomain(domain);
        BlockRule br = blockRuleRepository
                .findByDomainIgnoreCaseAndStatus(d, BlockRuleStatus.ATIVO)
                .orElseThrow(() -> new ResourceNotFoundException("Domínio não encontrado na blocklist: " + d));
        return toResponse(br);
    }

    private BlockRuleResponse toResponse(BlockRule br) {
        return new BlockRuleResponse(
                br.getId(),
                br.getDomain(),
                br.getStatus(),
                br.getMotivo(),
                br.getDataExpiracao(),
                br.getCreatedAt()
        );
    }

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
