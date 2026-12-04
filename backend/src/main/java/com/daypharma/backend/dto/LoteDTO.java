package com.daypharma.backend.dto;

import java.time.LocalDate;

public record LoteDTO(Long id, Long produtoId, String lote, LocalDate validade, String local, Integer quantidade) {}
