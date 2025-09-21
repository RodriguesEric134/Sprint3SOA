package com.fiap.sprint.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/**
 * Requisição para criação de uma regra de bloqueio.
 */
public record BlockRuleRequest(

        @NotBlank(message = "O domínio é obrigatório")
        String domain,

        @NotBlank(message = "O motivo é obrigatório")
        String motivo,

        @NotNull(message = "A data de expiração é obrigatória")
        @Future(message = "A data de expiração deve ser no futuro")
        LocalDate dataExpiracao
) {}
