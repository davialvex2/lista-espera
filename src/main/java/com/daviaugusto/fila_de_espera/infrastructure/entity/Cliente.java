package com.daviaugusto.fila_de_espera.infrastructure.entity;

import com.daviaugusto.fila_de_espera.infrastructure.enums.CategoriaEnum;
import com.daviaugusto.fila_de_espera.infrastructure.enums.PrioridadeEnum;
import com.daviaugusto.fila_de_espera.infrastructure.enums.StatusEnum;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Cliente {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Enumerated(EnumType.STRING)
    private PrioridadeEnum prioridade;
    @Enumerated(EnumType.STRING)
    private CategoriaEnum categoria;
    private String contato;
    @Enumerated(EnumType.STRING)
    private StatusEnum status;
    private int posicao;
    @ManyToOne
    @JoinColumn(name = "fila_id")
    @JsonIgnore
    private Fila fila;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "historico_id")
    private Historico historico;

    public Cliente() {
    }

    public Cliente(Long id, String nome, PrioridadeEnum prioridade, CategoriaEnum categoria, String contato, StatusEnum status, Fila fila, Historico historico, int posicao) {
        this.id = id;
        this.nome = nome;
        this.prioridade = prioridade;
        this.categoria = categoria;
        this.contato = contato;
        this.status = status;
        this.fila = fila;
        this.historico = historico;
        this.posicao = posicao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public PrioridadeEnum getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(PrioridadeEnum prioridade) {
        this.prioridade = prioridade;
    }

    public CategoriaEnum getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaEnum categoria) {
        this.categoria = categoria;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public Fila getFila() {
        return fila;
    }

    public void setFila(Fila fila) {
        this.fila = fila;
    }

    public Historico getHistorico() {
        return historico;
    }

    public void setHistorico(Historico historico) {
        this.historico = historico;
    }

    public int getPosicao() {
        return posicao;
    }

    public void setPosicao(int posicao) {
        this.posicao = posicao;
    }
}
