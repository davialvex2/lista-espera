package com.daviaugusto.fila_de_espera.infrastructure.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Historico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(cascade = CascadeType.ALL)
    @JsonIgnore
    private Cliente cliente;
    private LocalDateTime horaChegada;
    private LocalDateTime horaAtendimento;

    public Historico() {
    }

    public Historico(Long id, Cliente cliente, LocalDateTime horaChegada, LocalDateTime horaAtendimento) {
        this.id = id;
        this.cliente = cliente;
        this.horaChegada = horaChegada;
        this.horaAtendimento = horaAtendimento;
    }

    public Historico(LocalDateTime horaChegada){
        this.horaChegada = horaChegada;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public LocalDateTime getHoraChegada() {
        return horaChegada;
    }

    public void setHoraChegada(LocalDateTime horaChegada) {
        this.horaChegada = horaChegada;
    }

    public LocalDateTime getHoraAtendimento() {
        return horaAtendimento;
    }

    public void setHoraAtendimento(LocalDateTime horaAtendimento) {
        this.horaAtendimento = horaAtendimento;
    }

}
