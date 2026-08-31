package com.autosync.api.service;

import com.autosync.api.dto.OficinaRequestDTO;
import com.autosync.api.model.Oficina;
import com.autosync.api.repository.OficinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OficinaService {

    private final OficinaRepository repository;

    public OficinaService(OficinaRepository repository) {
        this.repository = repository;
    }

    public Oficina cadastrar(OficinaRequestDTO dto) {
        if (repository.existsByCnpj(dto.cnpj())) {
            throw new RuntimeException("Operaçao negada: Já existe uma oficina com este CNPJ.");
        }

        Oficina novaOficina = new Oficina();
        novaOficina.setNomeFantasia(dto.nomeFantasia());
        novaOficina.setCnpj(dto.cnpj());
        novaOficina.setEndereco(dto.endereco());
        novaOficina.setTelefoneWhatsapp(dto.telefoneWhatsapp());

        return repository.save(novaOficina);
    }

    public List<Oficina> listarTodas() {
        return repository.findAll();
    }
}
