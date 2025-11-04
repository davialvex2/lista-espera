package com.daviaugusto.fila_de_espera.infrastructure.dtos;

public class MetricasDTO {

    private String tempoMedioAtendimento;
    private Integer numeroAtendimentos;

    public MetricasDTO(){
    }

    public MetricasDTO(String tempoMedioAtendimento, Integer numeroAtendimentos) {
        this.tempoMedioAtendimento = tempoMedioAtendimento;
        this.numeroAtendimentos = numeroAtendimentos;
    }

    public String getTempoMedioAtendimento() {
        return tempoMedioAtendimento;
    }

    public void setTempoMedioAtendimento(String tempoMedioAtendimento) {
        this.tempoMedioAtendimento = tempoMedioAtendimento;
    }

    public Integer getNumeroAtendimentos() {
        return numeroAtendimentos;
    }

    public void setNumeroAtendimentos(Integer numeroAtendimentos) {
        this.numeroAtendimentos = numeroAtendimentos;
    }
}
