package com.papois.lanchonete.view;

import com.papois.lanchonete.dto.ProdutoRankingDTO;
import com.papois.lanchonete.dto.RelatorioVendasDTO;

/**
 * View - formata o relatório de vendas (RF05) para exibição.
 */
public class RelatorioVendasView {

    public static String formatar(RelatorioVendasDTO relatorio) {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("   RELATÓRIO DE VENDAS - PAPOI'S\n");
        sb.append("   Período: ").append(relatorio.getInicio())
                .append(" a ").append(relatorio.getFim()).append("\n");
        sb.append("=========================================\n");
        sb.append("Pedidos pagos.....: ").append(relatorio.getQuantidadePedidosPagos()).append("\n");
        sb.append(String.format("Total vendido.....: R$ %.2f%n", relatorio.getTotalVendido()));
        sb.append("-----------------------------------------\n");
        sb.append("Produtos mais vendidos:\n");

        int posicao = 1;
        for (ProdutoRankingDTO item : relatorio.getProdutosMaisVendidos()) {
            sb.append(String.format("%d. %-25s %d un.%n",
                    posicao++, item.getNomeProduto(), item.getQuantidadeVendida()));
        }

        sb.append("=========================================\n");
        return sb.toString();
    }
}
