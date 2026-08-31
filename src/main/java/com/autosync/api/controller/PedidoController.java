package com.autosync.api.controller;

import com.autosync.api.dto.PedidoRequestDTO;
import com.autosync.api.model.Pedido;
import com.autosync.api.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public Pedido abrirPedido(@Valid @RequestBody PedidoRequestDTO dto) {
        return service.abrirPedido(dto);
    }
    @GetMapping
    public List<Pedido> listarTodos() {
        return service.listarTodos();
    }
}
