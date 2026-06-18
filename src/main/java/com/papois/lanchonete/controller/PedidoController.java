package com.papois.lanchonete.controller;

import com.papois.lanchonete.dto.ComprovanteDTO;
import com.papois.lanchonete.dto.PedidoRequestDTO;
import com.papois.lanchonete.model.Pedido;
import com.papois.lanchonete.service.PedidoService;
import com.papois.lanchonete.view.ComprovanteView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller - expõe RF02 (Registrar pedidos), RF03 (Emitir comprovante)
 * e RF06 (Consultar histórico de pedidos) via API REST.
 */
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    @Autowired
    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // RF02 - registrar novo pedido
    @PostMapping
    public ResponseEntity<Pedido> registrar(@RequestBody PedidoRequestDTO requestDTO) {
        Pedido pedido = pedidoService.registrarPedido(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    // RF03 - emitir comprovante em formato JSON (DTO)
    @PostMapping("/{id}/pagamento")
    public ResponseEntity<ComprovanteDTO> emitirComprovante(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(pedidoService.emitirComprovante(id));
    }

    // RF03 - mesma operação, devolvendo o comprovante já formatado em texto (View)
    @PostMapping(value = "/{id}/pagamento/texto", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> emitirComprovanteTexto(@PathVariable("id") Integer id) {
        ComprovanteDTO comprovante = pedidoService.emitirComprovante(id);
        return ResponseEntity.ok(ComprovanteView.formatar(comprovante));
    }

    // RF06 - histórico de pedidos de um cliente
    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<Pedido>> consultarHistorico(@PathVariable("idCliente") Integer idCliente) {
        return ResponseEntity.ok(pedidoService.consultarHistorico(idCliente));
    }

    @PostMapping("/{id}/cancelamento")
    public ResponseEntity<Void> cancelar(@PathVariable("id") Integer id) {
        pedidoService.cancelarPedido(id);
        return ResponseEntity.noContent().build();
    }
}
