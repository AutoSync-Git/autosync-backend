package com.autosync.api.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CNPJ;

public record DistribuidoraRequestDTO(

        @NotBlank(message = "O Nome Fantasia é obrigatório.")
        String nomeFantasia,

        @NotBlank(message = "O CNPJ é obrigatório.")
        @CNPJ(message = "O formato do CNPJ é inválido")
        String cnpj,

        @NotBlank(message = "O Endereço é obrigatório.")
        String endereco,

        @NotBlank(message = "O Telefone/Whatsapp é obrigatório.")
        String telefoneWhatsapp,

        @NotBlank(message = "O Raio de Atendimento é obrigatório.")
        String raioAtendimentoKm
) {
}
