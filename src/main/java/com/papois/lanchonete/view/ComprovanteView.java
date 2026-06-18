package com.papois.lanchonete.view;

import com.papois.lanchonete.dto.ComprovanteDTO;
import com.papois.lanchonete.dto.ItemComprovanteDTO;

import java.time.format.DateTimeFormatter;

/**
 * View - responsável apenas por formatar/exibir o comprovante (RF03).
 * Não acessa banco de dados nem contém regra de negócio: recebe um DTO
 * já pronto vindo do Service e devolve um texto formatado para exibição
 * (console, impressão térmica, retorno textual da API, etc.).
 */
public class ComprovanteView {

    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static String formatar(ComprovanteDTO comprovante) {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("        LANCHONETE PAPOI'S 🍌\n");
        sb.append("       Comprovante de Pagamento\n");
        sb.append("=========================================\n");
        sb.append("Pedido nº: ").append(comprovante.getIdPedido()).append("\n");
        sb.append("Cliente..: ").append(comprovante.getNomeCliente()).append("\n");
        sb.append("Data.....: ").append(comprovante.getDataPedido().format(FORMATO_DATA)).append("\n");
        sb.append("Status...: ").append(comprovante.getStatus()).append("\n");
        sb.append("-----------------------------------------\n");

        for (ItemComprovanteDTO item : comprovante.getItens()) {
            sb.append(String.format("%2dx %-22s R$ %8.2f%n",
                    item.getQuantidade(), item.getNomeProduto(), item.getSubtotal()));
        }

        sb.append("-----------------------------------------\n");
        sb.append(String.format("TOTAL: R$ %.2f%n", comprovante.getValorTotal()));
        sb.append("=========================================\n");
        sb.append("   Obrigado pela visita! Bananaaaa! 🍌\n");
        sb.append("=========================================\n");
        return sb.toString();
    }
}
