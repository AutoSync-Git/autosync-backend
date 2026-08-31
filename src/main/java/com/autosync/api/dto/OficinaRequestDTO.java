package com.autosync.api.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CNPJ;

public record OficinaRequestDTO(

        @NotBlank(message = "O Nome Fantasia é obrigatório.")
        String nomeFantasia,

        @NotBlank(message = "O CNPJ é obrigatório.")
        @CNPJ(message = "O formato do CNPJ é invalido.")
        String cnpj,

        @NotBlank(message = "O Endereço é obrigaótio.")
        String endereco,

        @NotBlank(message = "O Telefone/Whatsapp é obrigatório.")
        String telefoneWhatsapp
) {
}
