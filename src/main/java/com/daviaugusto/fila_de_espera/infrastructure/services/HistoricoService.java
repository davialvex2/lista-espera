package com.daviaugusto.fila_de_espera.infrastructure.services;

import com.daviaugusto.fila_de_espera.infrastructure.dtos.MetricasDTO;
import com.daviaugusto.fila_de_espera.infrastructure.entity.Cliente;
import com.daviaugusto.fila_de_espera.infrastructure.entity.Historico;
import com.daviaugusto.fila_de_espera.infrastructure.repositories.ClienteRepository;
import com.daviaugusto.fila_de_espera.infrastructure.repositories.HistoricoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;


@Service
public class HistoricoService {


    @Autowired
    HistoricoRepository historicoRepository;

    @Autowired
    ClienteRepository clienteRepository;

    public void marcarChegada(Cliente cliente){
        Historico historico = new Historico(LocalDateTime.now());
        historico.setCliente(cliente);
        cliente.setHistorico(historico);
        historicoRepository.save(historico);
    }

    public void marcarSaida(Cliente cliente){
        cliente.getHistorico().setHoraAtendimento(LocalDateTime.now());
        clienteRepository.save(cliente);
        historicoRepository.save(cliente.getHistorico());
    }


    public long buscarTempoAtendimento(Cliente cliente){
        List<Historico> historicos = historicoRepository.findAll();
        //Pegando da lista todos atendimentos que foram encerrados
        List<Historico> listaFiltrada = historicos.stream().filter(historico -> historico.getHoraAtendimento()!= null).toList();

        //Se a lista estiver vazia pega o a posição do cliente e multiplica por 5 minutos
        if(listaFiltrada.isEmpty()){
            long tempo = cliente.getPosicao();
            long resultado = tempo * 5;
            return resultado;
        }
        else {
            long tempoTotal = 0L;
            long quantidade = listaFiltrada.size();
            for (Historico h : listaFiltrada) {
                Duration duracarao = Duration.between(h.getHoraChegada(), h.getHoraAtendimento());
                long diferenca = duracarao.toMinutes();
                tempoTotal = +diferenca;
            }
            return tempoTotal / quantidade * cliente.getPosicao();
        }

    }

  public MetricasDTO buscarMetricas() {
      List<Historico> historicos = historicoRepository.findAll();
      List<Historico> listaFiltrada = historicos.stream().filter(historico -> historico.getHoraAtendimento() != null).toList();

      MetricasDTO metricas = new MetricasDTO();

      if (listaFiltrada.isEmpty()) {
          metricas.setTempoMedioAtendimento(5 + "min");
      } else {
          long tempoTotal = 0L;
          long quantidade = listaFiltrada.size();
          for (Historico h : listaFiltrada) {
              Duration duracarao = Duration.between(h.getHoraChegada(), h.getHoraAtendimento());
              long diferenca = duracarao.toMinutes();
              tempoTotal =+ diferenca;
          }
          Long resultado = tempoTotal / quantidade;
          metricas.setTempoMedioAtendimento(resultado + " minutos");
      }
      metricas.setNumeroAtendimentos(listaFiltrada.size());
      return metricas;
  }

}
