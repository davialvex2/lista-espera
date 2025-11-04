package com.daviaugusto.fila_de_espera.infrastructure.controller;


import com.daviaugusto.fila_de_espera.infrastructure.dtos.ChamadoDTO;
import com.daviaugusto.fila_de_espera.infrastructure.dtos.ClienteDTO;
import com.daviaugusto.fila_de_espera.infrastructure.dtos.ConsultaClienteDTO;
import com.daviaugusto.fila_de_espera.infrastructure.entity.Cliente;
import com.daviaugusto.fila_de_espera.infrastructure.entity.Fila;
import com.daviaugusto.fila_de_espera.infrastructure.enums.CategoriaEnum;
import com.daviaugusto.fila_de_espera.infrastructure.enums.PrioridadeEnum;
import com.daviaugusto.fila_de_espera.infrastructure.services.ClienteService;
import com.daviaugusto.fila_de_espera.infrastructure.services.FilaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fila")
public class FilaController {


    @Autowired
    FilaService filaService;

    @Autowired
    ClienteService clienteService;

    @PostMapping("/cliente")
    public ResponseEntity<ClienteDTO> salvarCliente(@RequestBody Cliente cliente){
        return ResponseEntity.ok(filaService.incluirClienteFila(cliente));
    }

    @PostMapping
    public ResponseEntity<Fila> salvarFila(@RequestBody Fila fila){
        return ResponseEntity.ok(filaService.criarFila(fila));
    }

    @GetMapping("/{categoriaEnum}")
    public ResponseEntity<List<Cliente>> listarClientes(@PathVariable CategoriaEnum categoriaEnum){
        return ResponseEntity.ok(filaService.listarClientes(categoriaEnum));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirCliente(@PathVariable Long id){
        filaService.cancelarInscricao(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{categoriaEnum}")
    public ResponseEntity<ChamadoDTO> chamarProximoFila(@PathVariable CategoriaEnum categoriaEnum){
        return ResponseEntity.ok(filaService.chamarProximoLista(categoriaEnum));
    }

    @GetMapping("/{id}/posicao")
    public ResponseEntity<ConsultaClienteDTO> buscarCliente(@PathVariable Long id){
        return ResponseEntity.ok(clienteService.buscarCliente(id));
    }



}
