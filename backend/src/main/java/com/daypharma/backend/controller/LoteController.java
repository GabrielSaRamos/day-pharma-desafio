package com.daypharma.backend.controller;

import com.daypharma.backend.entity.LoteEntity;
import com.daypharma.backend.enums.LocalizacaoType;
import com.daypharma.backend.service.LoteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lotes")
@CrossOrigin(origins = "http://localhost:3000") // Permite que o frontend acesse o controller
public class LoteController {

    private final LoteService loteService;

    public LoteController(LoteService loteService) {
        this.loteService = loteService;
    }

    @GetMapping
    public List<LoteEntity> listarLotes() {
        return loteService.buscarLotes();
    }

    @GetMapping("/codigo")
    public List<LoteEntity> buscarLotesCodigo(@RequestParam String lote) {
        return loteService.buscarLotesCodigo(lote);
    }

    @GetMapping("/localizacao")
    public List<LoteEntity> buscarLotesLocalizacao(@RequestParam LocalizacaoType localizacao) {
        return loteService.buscarLotesLocalizacao(localizacao);
    }

    @GetMapping("/proximos-vencimento")
    public List<LoteEntity> buscarLotesProximosDoVencimento(@RequestParam(defaultValue = "90") int dias) {
        return loteService.buscarLotesValidade(dias);
    }


}