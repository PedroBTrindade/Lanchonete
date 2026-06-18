package com.papois.lanchonete.service;

import com.papois.lanchonete.dto.ProdutoRankingDTO;
import com.papois.lanchonete.dto.RelatorioVendasDTO;
import com.papois.lanchonete.repository.ItemPedidoRepository;
import com.papois.lanchonete.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service - regras de negócio para geração de relatórios.
 * Atende RF05 - Gerar relatórios de vendas.
 */
@Service
public class RelatorioService {

    private final PedidoRepository pedidoRepository;
    private final ItemPedidoRepository itemPedidoRepository;

    @Autowired
    public RelatorioService(PedidoRepository pedidoRepository,
                             ItemPedidoRepository itemPedidoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.itemPedidoRepository = itemPedidoRepository;
    }

    /**
     * Gera o relatório de vendas (faturamento + ranking de produtos)
     * para o período informado, considerando apenas pedidos com status PAGO.
     */
    public RelatorioVendasDTO gerarRelatorioVendas(LocalDate inicio, LocalDate fim) {
        LocalDateTime inicioDia = inicio.atStartOfDay();
        LocalDateTime fimDia = fim.atTime(23, 59, 59);

        var totalVendido = pedidoRepository.somarValorVendidoNoPeriodo(inicioDia, fimDia);
        var quantidadePedidos = pedidoRepository.contarPedidosPagosNoPeriodo(inicioDia, fimDia);

        List<ProdutoRankingDTO> ranking = itemPedidoRepository.rankingProdutosMaisVendidos()
                .stream()
                .map(linha -> new ProdutoRankingDTO((String) linha[0], (Long) linha[1]))
                .collect(Collectors.toList());

        return new RelatorioVendasDTO(inicio, fim, totalVendido, quantidadePedidos, ranking);
    }
}
