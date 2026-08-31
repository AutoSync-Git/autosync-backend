package com.autosync.api.service;

import com.autosync.api.dto.DistribuidoraRequestDTO;
import com.autosync.api.model.Distribuidora;
import com.autosync.api.repository.DistribuidoraRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DistribuidoraService {

    private final DistribuidoraRepository repository;

    public DistribuidoraService(DistribuidoraRepository repository) {
        this.repository = repository;
    }

    public Distribuidora cadastrar(DistribuidoraRequestDTO dto) {
        if (repository.existsByCnpj(dto.cnpj())) {
            throw new RuntimeException("Operação negada: Já existe uma distribuidora com este CNPJ.");
        }

        Distribuidora novaDistribuidora = new Distribuidora();
        novaDistribuidora.setNomeFantasia(dto.nomeFantasia());
        novaDistribuidora.setCnpj(dto.cnpj());
        novaDistribuidora.setEndereco(dto.endereco());
        novaDistribuidora.setTelefoneWhatsapp(dto.telefoneWhatsapp());
        novaDistribuidora.setRaioAtendimento(dto.raioAtendimentoKm());

        return repository.save(novaDistribuidora);
    }

    public List<Distribuidora> listarTodas() {
        return repository.findAll();
    }
}
