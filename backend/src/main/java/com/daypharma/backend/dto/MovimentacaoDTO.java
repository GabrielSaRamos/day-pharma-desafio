package com.daypharma.backend.dto;


import java.time.Instant;

public record MovimentacaoDTO(Long id, Long loteId, String tipo, Integer quantidade, Instant data, String observacao) {}
