package com.github.vitinhosousa.ms.produto.dto;

public class ProdutoInputDTO {

    private String nome;
    private String descricao;
    private double valor;

    public ProdutoInputDTO() {
    }

    public ProdutoInputDTO(String nome, String descricao, double valor) {
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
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
