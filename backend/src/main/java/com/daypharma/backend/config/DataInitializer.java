package com.daypharma.backend.config;

import com.daypharma.backend.dto.*;
import com.daypharma.backend.entity.*;
import com.daypharma.backend.enums.LocalizacaoType;
import com.daypharma.backend.enums.MovimentacaoType;
import com.daypharma.backend.repository.*;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProdutoRepository produtoRepository;
    private final LoteRepository loteRepository;
    private final MovimentacaoRepository movimentacaoRepository;
    private final ObjectMapper objectMapper;

    public DataInitializer(
            ProdutoRepository produtoRepository,
            LoteRepository loteRepository,
            MovimentacaoRepository movimentacaoRepository,
            ObjectMapper objectMapper
    ) {
        this.produtoRepository = produtoRepository;
        this.loteRepository = loteRepository;
        this.movimentacaoRepository = movimentacaoRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {

        carregarProdutos();
        carregarLotes();
        carregarMovimentacoes();

    }

    private void carregarProdutos() throws Exception {

        List<ProdutoDTO> produtos = objectMapper.readValue(
                new ClassPathResource("dados/produtos.json").getInputStream(),
                new TypeReference<>() {}
        );

        for (ProdutoDTO dto : produtos) {

            if (produtoRepository.existsById(dto.id())) {
                continue;
            }

            ProdutoEntity produtoEntity = new ProdutoEntity();

            produtoEntity.setId(dto.id());
            produtoEntity.setCodigo(dto.codigo());
            produtoEntity.setNome(dto.nome());
            produtoEntity.setCategoria(dto.categoria());
            produtoEntity.setEstoqueMinimo(dto.estoqueMinimo());

            produtoRepository.save(produtoEntity);
        }
    }

    private void carregarLotes() throws Exception {

        List<LoteDTO> lotes = objectMapper.readValue(
                new ClassPathResource("dados/lotes.json").getInputStream(),
                new TypeReference<>() {}
        );

        for (LoteDTO dto : lotes) {

            if (loteRepository.existsById(dto.id())) {
                continue;
            }

            ProdutoEntity produtoEntity = produtoRepository.findById(dto.produtoId())
                    .orElseThrow(() -> new RuntimeException(
                            "Produto não encontrado: " + dto.produtoId()
                    ));

            LoteEntity loteEntity = new LoteEntity();

            loteEntity.setId(dto.id());
            loteEntity.setProduto(produtoEntity);
            loteEntity.setLote(dto.lote());
            loteEntity.setValidade(dto.validade());
            loteEntity.setLocalizacao(LocalizacaoType.valueOf(dto.local()));
            loteEntity.setQuantidade(dto.quantidade());

            loteRepository.save(loteEntity);
        }
    }

    private void carregarMovimentacoes() throws Exception {

        List<MovimentacaoDTO> movimentacoes = objectMapper.readValue(
                new ClassPathResource("dados/movimentacoes.json").getInputStream(),
                new TypeReference<>() {}
        );

        for (MovimentacaoDTO dto : movimentacoes) {

            if (movimentacaoRepository.existsById(dto.id())) {
                continue;
            }

            LoteEntity loteEntity = loteRepository.findById(dto.loteId())
                    .orElseThrow(() -> new RuntimeException(
                            "Lote não encontrado: " + dto.loteId()
                    ));

            MovimentacaoEntity movimentacaoEntity = new MovimentacaoEntity();

            movimentacaoEntity.setId(dto.id());
            movimentacaoEntity.setLote(loteEntity);
            movimentacaoEntity.setTipo(MovimentacaoType.valueOf(dto.tipo()));
            movimentacaoEntity.setQuantidade(dto.quantidade());
            movimentacaoEntity.setData(dto.data());
            movimentacaoEntity.setObservacao(dto.observacao());

            movimentacaoRepository.save(movimentacaoEntity);
        }
    }
}