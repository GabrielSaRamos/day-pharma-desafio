package com.daypharma.backend.service;

import com.daypharma.backend.entity.ProdutoEntity;
import com.daypharma.backend.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    // Construtor
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    // List pois sao varios produtos cadastrados no banco de dados
    public List<ProdutoEntity> buscarProdutos() {
        return produtoRepository.findAll();
    }

    public ProdutoEntity buscarProdutoID(Long id) {
        // O findByID pode vir null, entao lanço uma exceção com uma mensagem!
        return produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public List<ProdutoEntity> pesquisarProdutos(String nome, String codigo){
        return produtoRepository.findByNomeContainingIgnoreCaseOrCodigoIgnoreCase(nome, codigo);
    }

    public List<ProdutoEntity> buscarProdutosComEstoqueBaixo() {
        return produtoRepository.buscarProdutosComEstoqueBaixo();
    }

}
