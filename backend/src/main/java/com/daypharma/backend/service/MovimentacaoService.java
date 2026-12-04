package com.daypharma.backend.service;

import com.daypharma.backend.entity.LoteEntity;
import com.daypharma.backend.entity.MovimentacaoEntity;
import com.daypharma.backend.enums.MovimentacaoType;
import com.daypharma.backend.repository.LoteRepository;
import com.daypharma.backend.repository.MovimentacaoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final LoteRepository loteRepository;

    // Construtor
    public MovimentacaoService(MovimentacaoRepository movimentacaoRepository, LoteRepository loteRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.loteRepository = loteRepository;
    }

    public List<MovimentacaoEntity> buscarMovimentacoes() {
        return movimentacaoRepository.findAll();
    }

    @Transactional //se uma operação falhar, a transação é revertida!
    public MovimentacaoEntity registrarMovimentacao(Long loteId, MovimentacaoType tipo, Integer quantidade, String observacao) {

        if(tipo == null) {
            throw new RuntimeException("O tipo de movimentação é obrigatório.");
        }

        if(quantidade == null || quantidade < 0) {
            throw new RuntimeException("A quantidade tem que ser maior que zero.");
        }

        LoteEntity lote = loteRepository.findById(loteId).orElseThrow(() -> new RuntimeException("Lote não encontrado."));

        if(tipo == MovimentacaoType.ENTRADA) {
            lote.setQuantidade(lote.getQuantidade() + quantidade);
        } else {
            lote.setQuantidade(lote.getQuantidade() - quantidade);
        }

        loteRepository.save(lote);

        MovimentacaoEntity movimentacao = new MovimentacaoEntity();
        movimentacao.setLote(lote);
        movimentacao.setTipo(tipo);
        movimentacao.setQuantidade(quantidade);
        movimentacao.setData(Instant.now());
        movimentacao.setObservacao(observacao);

        return movimentacaoRepository.save(movimentacao);
    }

}
