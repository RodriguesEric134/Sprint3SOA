package com.fiap.sprint.dto.response;

import com.fiap.sprint.domain.enums.BlockRuleStatus;

import java.time.Instant;
import java.time.LocalDate;

/**
 * Resposta com dados de uma regra de bloqueio publicada.
 */
public record BlockRuleResponse(
        Long id,
        String domain,
        BlockRuleStatus status,
        String motivo,
        LocalDate dataExpiracao,
        Instant createdAt
) {}
