package com.fiap.sprint.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Requisição feita pelo cidadão para denunciar um site de apostas.
 */
public record ReportRequest(

        @NotBlank(message = "O domínio é obrigatório")
        String domain,

        @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres")
        String descricao,

        @Email(message = "E-mail inválido")
        String emailContato
) {}
