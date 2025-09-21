package com.fiap.sprint.dto.response;

import com.fiap.sprint.domain.enums.SiteStatus;

import java.time.Instant;

/**
 * Resposta com informações do site denunciado/classificado.
 */
public record SiteResponse(
        Long id,
        String domain,
        SiteStatus status,
        Integer riskScore,      // 0..100 (pode ser null enquanto não calculado)
        Instant createdAt,
        Instant updatedAt
) {}
