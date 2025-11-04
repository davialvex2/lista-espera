package com.daviaugusto.fila_de_espera.infrastructure.dtos;

public class ClienteDTO {

    private Long id;
    private Integer posiscao;


    public ClienteDTO() {
    }

    public ClienteDTO(Long id, Integer posiscao) {
        this.id = id;
        this.posiscao = posiscao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getPosiscao() {
        return posiscao;
    }

    public void setPosiscao(Integer posiscao) {
        this.posiscao = posiscao;
    }
}
