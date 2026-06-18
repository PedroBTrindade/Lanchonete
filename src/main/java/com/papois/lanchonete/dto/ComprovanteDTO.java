package com.papois.lanchonete.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class ComprovanteDTO {

    private Integer idPedido;
    private String nomeCliente;
    private LocalDateTime dataPedido;
    private String status;
    private List<ItemComprovanteDTO> itens;
    private BigDecimal valorTotal;

    public ComprovanteDTO(Integer idPedido, String nomeCliente, LocalDateTime dataPedido,
                           String status, List<ItemComprovanteDTO> itens, BigDecimal valorTotal) {
        this.idPedido = idPedido;
        this.nomeCliente = nomeCliente;
        this.dataPedido = dataPedido;
        this.status = status;
        this.itens = itens;
        this.valorTotal = valorTotal;
    }

    public Integer getIdPedido() {
        return idPedido;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public LocalDateTime getDataPedido() {
        return dataPedido;
    }

    public String getStatus() {
        return status;
    }

    public List<ItemComprovanteDTO> getItens() {
        return itens;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }
}
