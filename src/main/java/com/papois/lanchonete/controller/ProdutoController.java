package com.papois.lanchonete.controller;

import com.papois.lanchonete.model.Produto;
import com.papois.lanchonete.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller - expõe o cadastro de produtos (cardápio) e o RF04
 * (Controlar estoque) via API REST.
 */
@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    @Autowired
    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<Produto> cadastrar(@RequestBody Produto produto) {
        Produto salvo = produtoService.cadastrarProduto(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping
    public ResponseEntity<List<Produto>> listar() {
        return ResponseEntity.ok(produtoService.listarProdutos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(produtoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable("id") Integer id,
                                              @RequestBody Produto produto) {
        return ResponseEntity.ok(produtoService.atualizarProduto(id, produto));
    }

    // RF04 - repor estoque, ex.: PATCH /api/produtos/3/estoque?quantidade=20
    @PatchMapping("/{id}/estoque")
    public ResponseEntity<Produto> reporEstoque(@PathVariable("id") Integer id,
                                                 @RequestParam("quantidade") int quantidade) {
        return ResponseEntity.ok(produtoService.reporEstoque(id, quantidade));
    }

    // RF04 - alerta de estoque baixo
    @GetMapping("/estoque-baixo")
    public ResponseEntity<List<Produto>> listarEstoqueBaixo() {
        return ResponseEntity.ok(produtoService.listarProdutosComEstoqueBaixo());
    }
}
