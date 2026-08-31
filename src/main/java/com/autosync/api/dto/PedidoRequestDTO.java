package com.autosync.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PedidoRequestDTO(

        @NotBlank(message = "A descrição da peça é obrigatória.")
        String descricaoPeca,

        @NotNull(message = "A quantidade é obrigatória.")
        @Positive(message = "A quantidade deve ser maior que zero.")
        Integer quantidade,

        @NotNull(message = "O ID da oficina é obrigatório para abrir um pedido.")
        Long oficinaId
) {
}
