package com.papois.lanchonete.repository;

import com.papois.lanchonete.model.ItemPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

/**
 * Repository - acesso a dados de ITEM_PEDIDO.
 * Apoia o RF05 - Gerar relatórios de vendas (ranking de produtos mais vendidos).
 */
public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Integer> {

    List<ItemPedido> findByPedidoIdPedido(Integer idPedido);

    @Query("SELECT ip.produto.nomeProduto, SUM(ip.quantidade) AS totalVendido " +
           "FROM ItemPedido ip " +
           "WHERE ip.pedido.status = 'PAGO' " +
           "GROUP BY ip.produto.nomeProduto " +
           "ORDER BY totalVendido DESC")
    List<Object[]> rankingProdutosMaisVendidos();
}
