package com.papois.lanchonete.service;

import com.papois.lanchonete.exception.RecursoNaoEncontradoException;
import com.papois.lanchonete.model.Produto;
import com.papois.lanchonete.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Service - regras de negócio relacionadas ao cardápio (Produto).
 * Atende RF04 - Controlar estoque.
 */
@Service
public class ProdutoService {

    /** Abaixo deste valor o produto entra no alerta de "estoque baixo". */
    private static final int LIMITE_ESTOQUE_BAIXO = 10;

    private final ProdutoRepository produtoRepository;

    @Autowired
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto cadastrarProduto(Produto produto) {
        if (produto.getNomeProduto() == null || produto.getNomeProduto().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do produto é obrigatório.");
        }
        if (produto.getPreco() == null || produto.getPreco().signum() < 0) {
            throw new IllegalArgumentException("Preço do produto inválido.");
        }
        return produtoRepository.save(produto);
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Integer idProduto) {
        return produtoRepository.findById(idProduto)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Produto não encontrado. id=" + idProduto));
    }

    /** RF04 - repõe estoque de um produto (ex.: chegada de mercadoria). */
    public Produto reporEstoque(Integer idProduto, int quantidade) {
        Produto produto = buscarPorId(idProduto);
        produto.reporEstoque(quantidade);
        return produtoRepository.save(produto);
    }

    /** RF04 - lista produtos com estoque no nível de alerta. */
    public List<Produto> listarProdutosComEstoqueBaixo() {
        return produtoRepository.findByQuantidadeEstoqueLessThanEqual(LIMITE_ESTOQUE_BAIXO);
    }

    public Produto atualizarProduto(Integer idProduto, Produto dadosAtualizados) {
        Produto existente = buscarPorId(idProduto);
        existente.setNomeProduto(dadosAtualizados.getNomeProduto());
        existente.setDescricao(dadosAtualizados.getDescricao());
        existente.setPreco(dadosAtualizados.getPreco());
        return produtoRepository.save(existente);
    }
}
