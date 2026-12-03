package com.example.gestioneOrdini.repository.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "RIGA_ORDINE")
@NoArgsConstructor
@Data
public class RigaOrdine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prodotto_id", nullable = false)
    private Prodotto prodotto;

    @Column(nullable = false)
    private Integer quantita;

    @Column(nullable = false)
    private Double prezzoUnitario;

    @Column(nullable = false)
    private Double totaleRiga;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ordine_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Ordine ordine;
}
