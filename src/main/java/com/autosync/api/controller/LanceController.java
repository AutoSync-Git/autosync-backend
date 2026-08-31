package com.autosync.api.controller;

import com.autosync.api.dto.LanceRequestDTO;
import com.autosync.api.dto.LanceResponseDTO;
import com.autosync.api.model.Lance;
import com.autosync.api.service.LanceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/lances")
public class LanceController {

    private final LanceService service;

    public LanceController(LanceService service) {
        this.service = service;
    }

    @PostMapping
    public Lance darLance(@Valid @RequestBody LanceRequestDTO dto) {
        return service.darLance(dto);
    }

    @GetMapping
    public List<Lance> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/pedido/{pedidoId}")
    public List<LanceResponseDTO> listarLancesDoPedido(@PathVariable Long pedidoId) {
        return service.listarLancesDoPedido(pedidoId);
    }
}
