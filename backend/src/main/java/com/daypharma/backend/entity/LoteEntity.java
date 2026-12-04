package com.daypharma.backend.entity;

import com.daypharma.backend.enums.LocalizacaoType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "lotes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoteEntity {

    @Id
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY) // Muitos lotes podem pertencer a um produto
    @JoinColumn(name = "produto_id", nullable = false) //Cria uma chave estrangeira
    private ProdutoEntity produto;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LocalizacaoType localizacao;

    @Column(nullable = false, unique = true)
    private String lote;

    @Column(nullable = false)
    private LocalDate validade;

    @Column(nullable = false)
    private Integer quantidade;
}