package com.daviaugusto.fila_de_espera.infrastructure.repositories;

import com.daviaugusto.fila_de_espera.infrastructure.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    @Query(value = "UPDATE Cliente SET posicao = :newPosition WHERE id = :id", nativeQuery = true)
    void atualizarPosicao(Long id, int posicao);

    @Query(value = "SELECT * FROM public.cliente WHERE fila_id = :idFila ORDER BY posicao ASC", nativeQuery = true)
    List<Cliente> buscarOrdenados(Long idFila);
}
