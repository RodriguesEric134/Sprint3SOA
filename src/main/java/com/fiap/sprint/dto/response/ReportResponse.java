package com.fiap.sprint.dto.response;

import java.time.Instant;

/**
 * Resposta para operações de denúncia.
 */
public record ReportResponse(
        Long id,
        String domain,
        String descricao,
        String emailContato,
        Long siteId,
        Instant createdAt
) {}
