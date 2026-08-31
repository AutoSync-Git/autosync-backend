package com.autosync.api.service;

import com.autosync.api.dto.LanceRequestDTO;
import com.autosync.api.dto.LanceResponseDTO;
import com.autosync.api.model.Distribuidora;
import com.autosync.api.model.Lance;
import com.autosync.api.model.Pedido;
import com.autosync.api.repository.DistribuidoraRepository;
import com.autosync.api.repository.LanceRepository;
import com.autosync.api.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class LanceService {

    private final LanceRepository lanceRepository;
    private final DistribuidoraRepository distribuidoraRepository;
    private final PedidoRepository pedidoRepository;

    public LanceService(LanceRepository lanceRepository, DistribuidoraRepository distribuidoraRepository, PedidoRepository pedidoRepository) {
        this.lanceRepository = lanceRepository;
        this.distribuidoraRepository = distribuidoraRepository;
        this.pedidoRepository = pedidoRepository;
    }

    public Lance darLance(LanceRequestDTO dto) {

        Distribuidora distribuidora = distribuidoraRepository.findById(dto.distribuidoraId())
                .orElseThrow(() -> new RuntimeException("Operação negada: Distribuidora não encontrada."));

        Pedido pedido = pedidoRepository.findById(dto.pedidoId())
                .orElseThrow(() -> new RuntimeException("Operação negada: Pedido não encontrado."));

        if (!"ABERTO".equals(pedido.getStatus())) {
            throw new RuntimeException("Operação negada: Este pedido não está mais recebendo lances.");
        }

        Lance novoLance = new Lance();
        novoLance.setValor(dto.valor());
        novoLance.setDistribuidora(distribuidora);
        novoLance.setPedido(pedido);
        novoLance.setDataHora(LocalDateTime.now());

        return lanceRepository.save(novoLance);
    }

    public List<LanceResponseDTO> listarLancesDoPedido(Long pedidoId) {

        List<Lance> lances = lanceRepository.findByPedidoId(pedidoId);

        List<LanceResponseDTO> lancesBlindados = new ArrayList<>();

        int contador = 1;
        for (Lance lance : lances) {
            String nomeOculto = "Opção " + contador;

            LanceResponseDTO dto = new LanceResponseDTO(
                    lance.getId(),
                    lance.getValor(),
                    lance.getDataHora(),
                    nomeOculto
            );

            lancesBlindados.add(dto);
            contador++;
        }

        return lancesBlindados;
    }

    public List<Lance> listarTodos() {
        return lanceRepository.findAll();
    }
}
