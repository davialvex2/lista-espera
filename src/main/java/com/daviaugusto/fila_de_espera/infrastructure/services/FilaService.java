package com.daviaugusto.fila_de_espera.infrastructure.services;

import com.daviaugusto.fila_de_espera.infrastructure.dtos.ChamadoDTO;
import com.daviaugusto.fila_de_espera.infrastructure.dtos.ClienteDTO;
import com.daviaugusto.fila_de_espera.infrastructure.entity.Cliente;
import com.daviaugusto.fila_de_espera.infrastructure.entity.Fila;
import com.daviaugusto.fila_de_espera.infrastructure.enums.CategoriaEnum;
import com.daviaugusto.fila_de_espera.infrastructure.enums.PrioridadeEnum;
import com.daviaugusto.fila_de_espera.infrastructure.enums.StatusEnum;
import com.daviaugusto.fila_de_espera.infrastructure.repositories.ClienteRepository;
import com.daviaugusto.fila_de_espera.infrastructure.repositories.FilaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class FilaService {


    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private FilaRepository filaRepository;

    @Autowired
    private HistoricoService historicoService;


    public Fila criarFila(Fila fila){
        fila.setClientes(null);
        return filaRepository.save(fila);
    }


    public ClienteDTO incluirClienteFila(Cliente cliente){
        Fila fila = filaRepository.findByCategoria(cliente.getCategoria());
        List<Cliente> listaCliente = fila.getClientes();

        if (cliente.getPrioridade().equals(PrioridadeEnum.PREFERENCIAL)) {
            PrioridadeEnum prioridade = PrioridadeEnum.PREFERENCIAL;
            int posicao = 0;
            int indice = 0;

            for (int i = listaCliente.size() - 1; i > posicao; i--) {  //ACHAR CLIENTE COM PRIORIDADE PREFERENCIAL
                if (listaCliente.get(i).getPrioridade() == prioridade) {
                    indice = i;
                    break;
                }
            }
            if (indice == 0 || indice + 2 == listaCliente.size() || indice +1 == listaCliente.size()) {
                cliente.setPosicao(listaCliente.size() +1);
                historicoService.marcarChegada(cliente);
                cliente.setStatus(StatusEnum.ESPERA);
                listaCliente.add(listaCliente.size(), cliente);
                fila.setClientes(listaCliente);
                cliente.setFila(fila);
                filaRepository.save(fila);
                clienteRepository.save(cliente);
                ClienteDTO clienteDTO = new ClienteDTO();
                clienteDTO.setPosiscao(listaCliente.size());
                clienteDTO.setId(cliente.getId());
                return clienteDTO;

            }

            cliente.setStatus(StatusEnum.ESPERA);
            historicoService.marcarChegada(cliente);
            listaCliente.add(indice + 3, cliente);
            cliente.setPosicao(indice + 4);
            this.atualizarPosicao(listaCliente);
            fila.setClientes(listaCliente);
            cliente.setFila(fila);
            filaRepository.save(fila);
            clienteRepository.save(cliente);
            ClienteDTO clienteDTO = new ClienteDTO();
            clienteDTO.setPosiscao(indice + 4);
            clienteDTO.setId(cliente.getId());
            return clienteDTO;

        }

        historicoService.marcarChegada(cliente);
        cliente.setStatus(StatusEnum.ESPERA);
        cliente.setPosicao(listaCliente.size() +1);
        listaCliente.add(listaCliente.size(), cliente);
        fila.setClientes(listaCliente);
        cliente.setFila(fila);
        filaRepository.save(fila);
        clienteRepository.save(cliente);
        ClienteDTO clienteDTO = new ClienteDTO();
        clienteDTO.setPosiscao(listaCliente.size());
        clienteDTO.setId(cliente.getId());
        return clienteDTO;

    }

    public List<Cliente> listarClientes(CategoriaEnum categoria){
        Fila fila = filaRepository.findByCategoria(categoria);
        return clienteRepository.buscarOrdenados(fila.getId());
    }


    public void atualizarPosicao(List<Cliente> lista){
            for (Cliente c : lista) {
                c.setPosicao(lista.indexOf(c) + 1);
                }
            }

    public void cancelarInscricao(Long id){
        Cliente cliente = clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        Fila fila = cliente.getFila();
        List<Cliente> listaclientes = fila.getClientes();
        cliente.setPosicao(0);
        cliente.setCategoria(null);
        cliente.setStatus(StatusEnum.DESISTENTE);
        historicoService.marcarSaida(cliente);
        cliente.setFila(null);
        clienteRepository.save(cliente);
        listaclientes.remove(cliente);
        atualizarPosicao(listaclientes);
        fila.setClientes(listaclientes);
        filaRepository.save(fila);
    }

    public ChamadoDTO chamarProximoLista(CategoriaEnum categoria){
        Fila fila = filaRepository.findByCategoria(categoria);
        List<Cliente> listaclientes = fila.getClientes();
        Cliente cliente = listaclientes.getFirst();
        cliente.setPosicao(0);
        cliente.setCategoria(null);
        historicoService.marcarSaida(cliente);
        cliente.setFila(null);
        cliente.setStatus(StatusEnum.ATENDIDO);
        clienteRepository.save(cliente);
        listaclientes.remove(cliente);
        atualizarPosicao(listaclientes);
        fila.setClientes(listaclientes);
        filaRepository.save(fila);
        ChamadoDTO chamadoDTO = new ChamadoDTO(cliente.getId(), cliente.getNome(), cliente.getPosicao());
        return chamadoDTO;
    }



    }


