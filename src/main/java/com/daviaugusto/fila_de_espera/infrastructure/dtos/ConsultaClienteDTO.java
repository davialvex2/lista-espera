package com.daviaugusto.fila_de_espera.infrastructure.dtos;

public class ConsultaClienteDTO {


    private int posicao;
    private String tempo;

    public ConsultaClienteDTO() {
    }

    public ConsultaClienteDTO(int posicao, String tempo) {
        this.posicao = posicao;
        this.tempo = tempo;
    }

    public int getPosicao() {
        return posicao;
    }

    public void setPosicao(int posicao) {
        this.posicao = posicao;
    }

    public String getTempo() {
        return tempo;
    }

    public void setTempo(String tempo) {
        this.tempo = tempo;
    }
}
