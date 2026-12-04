package com.daypharma.backend.controller;


import com.daypharma.backend.entity.MovimentacaoEntity;
import com.daypharma.backend.enums.MovimentacaoType;
import com.daypharma.backend.service.MovimentacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimentacoes")
@CrossOrigin(origins = "http://localhost:3000") // Permite que o frontend acesse o controller
public class MovimentacoesController {

    private final MovimentacaoService movimentacaoService;

    // Construtor
    public MovimentacoesController(MovimentacaoService movimentacaoService) {
        this.movimentacaoService = movimentacaoService;
    }

    @GetMapping
    public List<MovimentacaoEntity> buscarMovimentacoes() {
        return movimentacaoService.buscarMovimentacoes();
    }

    @PostMapping
    public MovimentacaoEntity movimentacaoEntity(@RequestParam Long loteId, @RequestParam  MovimentacaoType tipo, @RequestParam Integer quantidade, @RequestParam (required = false) String observacao)  {

        return movimentacaoService.registrarMovimentacao(loteId, tipo, quantidade, observacao);
    }


}
