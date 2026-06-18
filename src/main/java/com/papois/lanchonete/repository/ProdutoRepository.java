package com.papois.lanchonete.repository;

import com.papois.lanchonete.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * Repository - acesso a dados de PRODUTO.
 * Atende RF04 - Controlar estoque (consulta de itens com estoque baixo).
 */
public interface ProdutoRepository extends JpaRepository<Produto, Integer> {

    List<Produto> findByQuantidadeEstoqueLessThanEqual(Integer limite);

    List<Produto> findByNomeProdutoContainingIgnoreCase(String nome);
}
