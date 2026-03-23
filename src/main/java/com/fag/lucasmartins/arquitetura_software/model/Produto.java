package com.fag.lucasmartins.arquitetura_software.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private BigDecimal preco;
    private boolean isPremium;
    private int quantidadeEstoque;

    public Produto() {
    }

    public Produto(String nome, BigDecimal preco, boolean isPremium, int quantidadeEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.isPremium = isPremium;
        this.quantidadeEstoque = quantidadeEstoque;
        validarProdutoPremium();
        aplicarDescontoAtacado();
    }

    // Regra de Negócio 1: Validação de Marketing para Produtos Premium
    private void validarProdutoPremium() {
        if (this.isPremium && this.preco.compareTo(new BigDecimal("100.00")) < 0) {
            throw new IllegalArgumentException("Produtos da categoria Premium devem custar pelo menos R$ 100,00.");
        }
    }

    // Regra de Negócio 2: Desconto de Atacado
    private void aplicarDescontoAtacado() {
        if (this.quantidadeEstoque >= 10 && !this.isPremium) {
            // Aplica 10% de desconto para compras em atacado de produtos normais
            this.preco = this.preco.multiply(new BigDecimal("0.90"));
        }
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }
}