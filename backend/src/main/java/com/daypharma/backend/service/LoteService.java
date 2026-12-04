package com.daypharma.backend.service;

import com.daypharma.backend.entity.LoteEntity;
import com.daypharma.backend.enums.LocalizacaoType;
import com.daypharma.backend.repository.LoteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoteService {

    private final LoteRepository loteRepository;

    // Construtor
    public LoteService(LoteRepository loteRepository) {
        this.loteRepository = loteRepository;
    }

    public List<LoteEntity> buscarLotes() {
        return loteRepository.findAll();
    }

    public List<LoteEntity> buscarLotesCodigo(String lote) {
        return loteRepository.findByLoteContainingIgnoreCase(lote);
    }

    public List<LoteEntity> buscarLotesLocalizacao(LocalizacaoType localizacao) {
        return loteRepository.findByLocalizacao(localizacao);
    }

    public List<LoteEntity> buscarLotesValidade(Integer dias) {
       LocalDate hoje = LocalDate.now();
       LocalDate dataLimite = hoje.plusDays(dias);

       return loteRepository.findByValidadeBetween(hoje, dataLimite);
    }
}
