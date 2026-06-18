package com.papois.lanchonete.dto;

import java.util.List;

public class PedidoRequestDTO {

    private Integer idCliente;
    private List<ItemPedidoRequestDTO> itens;

    public PedidoRequestDTO() {
    }

    public PedidoRequestDTO(Integer idCliente, List<ItemPedidoRequestDTO> itens) {
        this.idCliente = idCliente;
        this.itens = itens;
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public List<ItemPedidoRequestDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedidoRequestDTO> itens) {
        this.itens = itens;
    }
}
