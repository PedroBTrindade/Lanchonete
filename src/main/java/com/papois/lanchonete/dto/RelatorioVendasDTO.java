package com.papois.lanchonete.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;


public class RelatorioVendasDTO {

    private LocalDate inicio;
    private LocalDate fim;
    private BigDecimal totalVendido;
    private Long quantidadePedidosPagos;
    private List<ProdutoRankingDTO> produtosMaisVendidos;

    public RelatorioVendasDTO(LocalDate inicio, LocalDate fim, BigDecimal totalVendido,
                               Long quantidadePedidosPagos, List<ProdutoRankingDTO> produtosMaisVendidos) {
        this.inicio = inicio;
        this.fim = fim;
        this.totalVendido = totalVendido;
        this.quantidadePedidosPagos = quantidadePedidosPagos;
        this.produtosMaisVendidos = produtosMaisVendidos;
    }

    public LocalDate getInicio() {
        return inicio;
    }

    public LocalDate getFim() {
        return fim;
    }

    public BigDecimal getTotalVendido() {
        return totalVendido;
    }

    public Long getQuantidadePedidosPagos() {
        return quantidadePedidosPagos;
    }

    public List<ProdutoRankingDTO> getProdutosMaisVendidos() {
        return produtosMaisVendidos;
    }
}
