package com.papois.lanchonete.repository;

import com.papois.lanchonete.model.Pedido;
import com.papois.lanchonete.model.StatusPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository - acesso a dados de PEDIDO.
 * Atende RF06 - Consultar histórico de pedidos
 * e dá suporte ao RF05 - Gerar relatórios de vendas.
 */
public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    // RF06 - histórico de pedidos de um cliente específico
    List<Pedido> findByClienteIdClienteOrderByDataPedidoDesc(Integer idCliente);

    List<Pedido> findByStatus(StatusPedido status);

    // RF05 - apoio ao relatório de vendas: total faturado em um período (somente pedidos PAGOS)
    @Query("SELECT COALESCE(SUM(p.valorTotal), 0) FROM Pedido p " +
           "WHERE p.status = 'PAGO' AND p.dataPedido BETWEEN :inicio AND :fim")
    BigDecimal somarValorVendidoNoPeriodo(@Param("inicio") LocalDateTime inicio,
                                          @Param("fim") LocalDateTime fim);

    @Query("SELECT COUNT(p) FROM Pedido p " +
           "WHERE p.status = 'PAGO' AND p.dataPedido BETWEEN :inicio AND :fim")
    Long contarPedidosPagosNoPeriodo(@Param("inicio") LocalDateTime inicio,
                                      @Param("fim") LocalDateTime fim);
}
