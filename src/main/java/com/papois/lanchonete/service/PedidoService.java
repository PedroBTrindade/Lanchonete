package com.papois.lanchonete.service;

import com.papois.lanchonete.dto.ItemComprovanteDTO;
import com.papois.lanchonete.dto.ItemPedidoRequestDTO;
import com.papois.lanchonete.dto.ComprovanteDTO;
import com.papois.lanchonete.dto.PedidoRequestDTO;
import com.papois.lanchonete.exception.RecursoNaoEncontradoException;
import com.papois.lanchonete.model.Cliente;
import com.papois.lanchonete.model.ItemPedido;
import com.papois.lanchonete.model.Pedido;
import com.papois.lanchonete.model.Produto;
import com.papois.lanchonete.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service - regras de negócio do fluxo de pedidos.
 * Atende RF02 (registrar pedido), RF03 (emitir comprovante)
 * e RF06 (consultar histórico de pedidos).
 */
@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteService clienteService;
    private final ProdutoService produtoService;

    @Autowired
    public PedidoService(PedidoRepository pedidoRepository,
                          ClienteService clienteService,
                          ProdutoService produtoService) {
        this.pedidoRepository = pedidoRepository;
        this.clienteService = clienteService;
        this.produtoService = produtoService;
    }

    /**
     * RF02 - Registrar pedido.
     * Para cada item solicitado: valida o produto, confere/baixa o estoque
     * (RF04) e monta o pedido com o valor total calculado automaticamente.
     */
    @Transactional
    public Pedido registrarPedido(PedidoRequestDTO requestDTO) {
        if (requestDTO.getItens() == null || requestDTO.getItens().isEmpty()) {
            throw new IllegalArgumentException("O pedido precisa ter ao menos um item.");
        }

        Cliente cliente = clienteService.buscarPorId(requestDTO.getIdCliente());
        Pedido pedido = new Pedido(cliente);

        for (ItemPedidoRequestDTO itemDTO : requestDTO.getItens()) {
            Produto produto = produtoService.buscarPorId(itemDTO.getIdProduto());

            // RF04 - garante que existe estoque antes de confirmar o item
            produto.baixarEstoque(itemDTO.getQuantidade());

            ItemPedido item = new ItemPedido(produto, itemDTO.getQuantidade());
            pedido.adicionarItem(item);
        }

        return pedidoRepository.save(pedido);
    }

    public Pedido buscarPorId(Integer idPedido) {
        return pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Pedido não encontrado. id=" + idPedido));
    }

    /** RF03 - Emite o comprovante de pagamento e marca o pedido como PAGO. */
    @Transactional
    public ComprovanteDTO emitirComprovante(Integer idPedido) {
        Pedido pedido = buscarPorId(idPedido);
        pedido.confirmarPagamento();
        pedidoRepository.save(pedido);

        List<ItemComprovanteDTO> itensComprovante = pedido.getItens().stream()
                .map(item -> new ItemComprovanteDTO(
                        item.getProduto().getNomeProduto(),
                        item.getQuantidade(),
                        item.getSubtotal()))
                .collect(Collectors.toList());

        return new ComprovanteDTO(
                pedido.getIdPedido(),
                pedido.getCliente().getNome(),
                pedido.getDataPedido(),
                pedido.getStatus().name(),
                itensComprovante,
                pedido.getValorTotal());
    }

    /** RF06 - Consultar histórico de pedidos de um cliente. */
    public List<Pedido> consultarHistorico(Integer idCliente) {
        // Garante que o cliente existe antes de buscar o histórico.
        clienteService.buscarPorId(idCliente);
        return pedidoRepository.findByClienteIdClienteOrderByDataPedidoDesc(idCliente);
    }

    @Transactional
    public void cancelarPedido(Integer idPedido) {
        Pedido pedido = buscarPorId(idPedido);
        pedido.cancelar();
        pedidoRepository.save(pedido);
    }
}
