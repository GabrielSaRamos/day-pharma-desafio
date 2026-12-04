package com.daypharma.backend.repository;

import com.daypharma.backend.entity.ProdutoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

// JpaRepository possui os metodos CRUD save(produto), findById(id), findAll(), deleteById(id), count(), existsById(id)
public interface ProdutoRepository extends JpaRepository<ProdutoEntity, Long> {

    // Estou fazendo uma lista personalizado por nome ou por codigo!! Spring JPA ajuda atraves do hibernate
    List<ProdutoEntity> findByNomeContainingIgnoreCaseOrCodigoIgnoreCase(String nome, String codigo);

    @Query("""
    SELECT p FROM ProdutoEntity p
    WHERE (
        SELECT COALESCE(SUM(l.quantidade), 0L)
        FROM LoteEntity l
        WHERE l.produto.id = p.id
    ) < p.estoqueMinimo
    """)    List<ProdutoEntity> buscarProdutosComEstoqueBaixo();

}
