package com.github.vitinhosousa.ms.produto.dto;

import com.github.vitinhosousa.ms.produto.entities.Produto;

import java.util.ArrayList;
import java.util.List;

public class ProdutoResponseDTO {

    private long id;
    private String nome;
    private String descricao;
    private double valor;

    public ProdutoResponseDTO(long id, double valor, String descricao, String nome) {
        this.id = id;
        this.valor = valor;
        this.descricao = descricao;
        this.nome = nome;
    }

    public static List<ProdutoResponseDTO> createMock() {
       return List.of(

               new ProdutoResponseDTO(1L,2500.0,"Smart TV LG 50 Polegadas", "Smart TV"),
               new ProdutoResponseDTO(2L, 250, "Mouse sem fio ultra leve", "Mouse sem fio")
       );






    }

    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }
}
