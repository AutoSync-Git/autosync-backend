package com.autosync.api.repository;

import com.autosync.api.model.Distribuidora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DistribuidoraRepository extends JpaRepository<Distribuidora, Long> {

    boolean existsByCnpj(String cnpj);
}
