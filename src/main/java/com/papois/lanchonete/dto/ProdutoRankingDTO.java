package com.papois.lanchonete.dto;

public class ProdutoRankingDTO {

    private String nomeProduto;
    private Long quantidadeVendida;

    public ProdutoRankingDTO(String nomeProduto, Long quantidadeVendida) {
        this.nomeProduto = nomeProduto;
        this.quantidadeVendida = quantidadeVendida;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public Long getQuantidadeVendida() {
        return quantidadeVendida;
    }
}
