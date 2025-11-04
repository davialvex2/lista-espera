package com.daviaugusto.fila_de_espera.infrastructure.entity;

import com.daviaugusto.fila_de_espera.infrastructure.enums.CategoriaEnum;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Fila {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private CategoriaEnum categoria;
    @OneToMany(mappedBy = "fila")
    private List<Cliente> clientes = new ArrayList<>();


    public Fila() {
    }

    public Fila(Long id, CategoriaEnum categoria, List<Cliente> clientes) {
        this.id = id;
        this.categoria = categoria;
        this.clientes = clientes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CategoriaEnum getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaEnum categoria) {
        this.categoria = categoria;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }
}
