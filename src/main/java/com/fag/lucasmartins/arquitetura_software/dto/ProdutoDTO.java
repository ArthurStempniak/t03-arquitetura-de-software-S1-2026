package com.fag.lucasmartins.arquitetura_software.dto;

import java.math.BigDecimal;

public class ProdutoDTO {

    private String nome;
    private BigDecimal preco;
    private boolean isPremium;
    private int quantidadeEstoque;

    public ProdutoDTO() {
    }

    public ProdutoDTO(String nome, BigDecimal preco, boolean isPremium, int quantidadeEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.isPremium = isPremium;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public void setPremium(boolean premium) {
        isPremium = premium;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }
}