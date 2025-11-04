package com.daviaugusto.fila_de_espera.infrastructure.repositories;

import com.daviaugusto.fila_de_espera.infrastructure.entity.Fila;
import com.daviaugusto.fila_de_espera.infrastructure.entity.Historico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoricoRepository extends JpaRepository<Historico, Long> {

}

