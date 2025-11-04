package com.daviaugusto.fila_de_espera.infrastructure.services;

import com.daviaugusto.fila_de_espera.infrastructure.dtos.ConsultaClienteDTO;
import com.daviaugusto.fila_de_espera.infrastructure.entity.Cliente;
import com.daviaugusto.fila_de_espera.infrastructure.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {


    @Autowired
    ClienteRepository clienteRepository;

    @Autowired
    HistoricoService historicoService;

    public ConsultaClienteDTO buscarCliente(Long id){
        Cliente cliente = clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        long tempo = historicoService.buscarTempoAtendimento(cliente);
        ConsultaClienteDTO clienteDTO = new ConsultaClienteDTO();
        clienteDTO.setPosicao(cliente.getPosicao());
        clienteDTO.setTempo(tempo + " min");
        return clienteDTO;
    }
}
