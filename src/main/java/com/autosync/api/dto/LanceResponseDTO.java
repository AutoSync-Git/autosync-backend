package com.autosync.api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record LanceResponseDTO(
        Long idLance,
        BigDecimal valor,
        LocalDateTime dataHora,
        String opcaoDistribuidora
) {
}
