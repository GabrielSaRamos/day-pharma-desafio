package com.daypharma.backend.dto;

public record ProdutoDTO(Long id, String codigo, String nome, String categoria, Integer estoqueMinimo) {}
