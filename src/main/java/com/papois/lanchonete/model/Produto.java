package com.papois.lanchonete.model;

import com.papois.lanchonete.exception.EstoqueInsuficienteException;
import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Model - Entidade PRODUTO (MER: PRODUTO)
 * Representa os pratos/itens do cardápio da Papoi's (tema Minions / banana).
 * Atende RF04 - Controlar estoque.
 */
@Entity
@Table(name = "produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_produto")
    private Integer idProduto;

    @Column(name = "nome_produto", nullable = false, length = 100)
    private String nomeProduto;

    @Column(name = "descricao", length = 255)
    private String descricao;

    @Column(name = "preco", nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    @Column(name = "quantidade_estoque", nullable = false)
    private Integer quantidadeEstoque;

    public Produto() {
    }

    public Produto(String nomeProduto, String descricao, BigDecimal preco, Integer quantidadeEstoque) {
        this.nomeProduto = nomeProduto;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    // ---------- Regras de negócio (RF04 - Controlar estoque) ----------

    public boolean possuiEstoqueSuficiente(int quantidade) {
        return this.quantidadeEstoque != null && this.quantidadeEstoque >= quantidade;
    }

    /** Dá baixa no estoque ao confirmar um item de pedido. */
    public void baixarEstoque(int quantidade) {
        if (!possuiEstoqueSuficiente(quantidade)) {
            throw new EstoqueInsuficienteException(
                "Estoque insuficiente para o produto '" + nomeProduto + "'. Disponível: "
                + quantidadeEstoque + ", solicitado: " + quantidade);
        }
        this.quantidadeEstoque -= quantidade;
    }

    /** Repõe estoque (ex.: chegada de novas bananas/mercadorias). */
    public void reporEstoque(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade de reposição não pode ser negativa.");
        }
        this.quantidadeEstoque += quantidade;
    }

    public boolean estoqueBaixo(int limiteMinimo) {
        return this.quantidadeEstoque <= limiteMinimo;
    }

    // ---- Getters e Setters ----
    public Integer getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Integer idProduto) {
        this.idProduto = idProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Integer getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(Integer quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }
}
