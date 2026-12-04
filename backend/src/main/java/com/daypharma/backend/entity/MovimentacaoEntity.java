package com.daypharma.backend.entity;

import com.daypharma.backend.enums.MovimentacaoType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "movimentacoes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MovimentacaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = false)
    private LoteEntity lote;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MovimentacaoType tipo;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(nullable = false)
    private Instant data;

    private String observacao;
}
