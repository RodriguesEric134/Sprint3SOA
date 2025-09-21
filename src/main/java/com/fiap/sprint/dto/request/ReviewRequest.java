package com.fiap.sprint.dto.request;

import com.fiap.sprint.domain.enums.SiteStatus;
import jakarta.validation.constraints.NotNull;

/**
 * Requisição feita pelo analista ao revisar um site denunciado.
 */
public record ReviewRequest(

        @NotNull(message = "O status é obrigatório")
        SiteStatus status,

        String observacoes
) {}
