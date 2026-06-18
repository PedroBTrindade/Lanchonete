package com.papois.lanchonete.dto;

import java.math.BigDecimal;

public class ItemComprovanteDTO {

    private String nomeProduto;
    private Integer quantidade;
    private BigDecimal subtotal;

    public ItemComprovanteDTO(String nomeProduto, Integer quantidade, BigDecimal subtotal) {
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.subtotal = subtotal;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }
}
