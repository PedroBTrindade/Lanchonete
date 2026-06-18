package com.papois.lanchonete.dto;

public class ItemPedidoRequestDTO {

    private Integer idProduto;
    private Integer quantidade;

    public ItemPedidoRequestDTO() {
    }

    public ItemPedidoRequestDTO(Integer idProduto, Integer quantidade) {
        this.idProduto = idProduto;
        this.quantidade = quantidade;
    }

    public Integer getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Integer idProduto) {
        this.idProduto = idProduto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}
