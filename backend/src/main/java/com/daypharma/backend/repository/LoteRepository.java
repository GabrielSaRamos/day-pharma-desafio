package com.daypharma.backend.repository;

import com.daypharma.backend.entity.LoteEntity;
import com.daypharma.backend.enums.LocalizacaoType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface LoteRepository extends JpaRepository<LoteEntity, Long> {

    List<LoteEntity> findByLocalizacao(LocalizacaoType localizacao);

    List<LoteEntity> findByLoteContainingIgnoreCase(String lote);

    List<LoteEntity> findByValidadeBetween(LocalDate inicio, LocalDate fim);
}
