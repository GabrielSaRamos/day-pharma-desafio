package com.daypharma.backend.controller;


import com.daypharma.backend.entity.ProdutoEntity;
import com.daypharma.backend.service.ProdutoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
@CrossOrigin(origins = "http://localhost:3000") // Permite que o frontend acesse o controller
public class ProdutoController {

    private final ProdutoService produtoService;

    // Construtor
    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping
    public List<ProdutoEntity> buscarProdutos() {
        return produtoService.buscarProdutos();
    }

    @GetMapping("/pesquisar")                   // recebe parâmetros enviados pela URL.
    public List<ProdutoEntity> pesquisarProdutos(@RequestParam String nome, @RequestParam String codigo) {
        return produtoService.pesquisarProdutos(nome, codigo);
    }

    @GetMapping("/estoque-baixo")
    public List<ProdutoEntity> buscarProdutosEstoqueBaixo() {
        return  produtoService.buscarProdutosComEstoqueBaixo();
    }



}
