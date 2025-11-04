package com.daviaugusto.fila_de_espera.infrastructure.repositories;

import com.daviaugusto.fila_de_espera.infrastructure.entity.Cliente;
import com.daviaugusto.fila_de_espera.infrastructure.entity.Fila;
import com.daviaugusto.fila_de_espera.infrastructure.enums.CategoriaEnum;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FilaRepository extends JpaRepository<Fila, Long> {

    Fila findByCategoria(CategoriaEnum categoria);



    @Query(value = "SELECT c.posicao FROM cliente c WHERE c.prioridade = 1 ORDER BY c.id DESC LIMIT 1;", nativeQuery = true)
    Integer buscarPorPreco();





}

