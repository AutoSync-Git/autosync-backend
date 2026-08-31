package com.autosync.api.repository;

import com.autosync.api.model.Lance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LanceRepository extends JpaRepository<Lance, Long> {

    List<Lance> findByPedidoId(Long pedidoId);
}
