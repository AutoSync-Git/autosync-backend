package com.autosync.api.controller;

import com.autosync.api.dto.DistribuidoraRequestDTO;
import com.autosync.api.model.Distribuidora;
import com.autosync.api.service.DistribuidoraService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/distribuidoras")
public class DistribuidoraController {

    private final DistribuidoraService service;

    public DistribuidoraController(DistribuidoraService service) {
        this.service = service;
    }

    @PostMapping
    public Distribuidora cadastrar(@Valid @RequestBody DistribuidoraRequestDTO dto) {
        return service.cadastrar(dto);
    }

    @GetMapping
    public List<Distribuidora> listarTodas() {
        return service.listarTodas();
    }
}
