package com.autosync.api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record LanceRequestDTO(

        @NotNull(message = "O valor do lance é obrigaatório.")
        @Positive(message = "O valor do lance deve ser maior que zero.")
        BigDecimal valor,

        @NotNull(message = "O ID da distribuidora é obrigaatório.")
        Long distribuidoraId,

        @NotNull(message = "O ID do pedido é obrigaatório.")
        Long pedidoId
) {
}
