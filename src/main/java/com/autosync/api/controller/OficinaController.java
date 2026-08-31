package com.autosync.api.controller;

import com.autosync.api.dto.OficinaRequestDTO;
import com.autosync.api.model.Oficina;
import com.autosync.api.service.OficinaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/oficinas")
public class OficinaController {

    private final OficinaService service;

    public OficinaController(OficinaService service){
        this.service = service;
    }

    @PostMapping
    public Oficina cadastrar(@Valid @RequestBody OficinaRequestDTO dto){
        return service.cadastrar(dto);
    }

    @GetMapping
    public List<Oficina> listarTodas(){
        return service.listarTodas();
    }
}
