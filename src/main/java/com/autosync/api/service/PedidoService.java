package com.autosync.api.service;

import com.autosync.api.dto.PedidoRequestDTO;
import com.autosync.api.model.Oficina;
import com.autosync.api.model.Pedido;
import com.autosync.api.repository.OficinaRepository;
import com.autosync.api.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final OficinaRepository oficinaRepository;

    public PedidoService(PedidoRepository pedidoRepository, OficinaRepository oficinaRepository) {
        this.pedidoRepository = pedidoRepository;
        this.oficinaRepository = oficinaRepository;
    }

    public Pedido abrirPedido(PedidoRequestDTO dto) {

        Oficina oficinaEncontrada = oficinaRepository.findById(dto.oficinaId())
                .orElseThrow(() -> new RuntimeException("Operação negada: A oficina informada não existe no sistema."));

        Pedido novoPedido = new Pedido();
        novoPedido.setDescricaoPeca(dto.descricaoPeca());
        novoPedido.setQuantidade(dto.quantidade());
        novoPedido.setStatus("ABERTO");
        novoPedido.setOficina(oficinaEncontrada);

        return pedidoRepository.save(novoPedido);
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }
}
