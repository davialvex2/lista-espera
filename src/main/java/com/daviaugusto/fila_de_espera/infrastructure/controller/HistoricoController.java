package com.daviaugusto.fila_de_espera.infrastructure.controller;

import com.daviaugusto.fila_de_espera.infrastructure.dtos.MetricasDTO;
import com.daviaugusto.fila_de_espera.infrastructure.services.HistoricoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/metricas")
public class HistoricoController {

    @Autowired
    HistoricoService historicoService;


    @GetMapping
    public ResponseEntity<MetricasDTO> buscarMetricas(){
        return ResponseEntity.ok(historicoService.buscarMetricas());
    }


}
