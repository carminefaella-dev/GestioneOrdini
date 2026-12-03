package com.example.gestioneOrdini.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dettagli di un prodotto a catalogo")
public class ProdottoResponse {
    @Schema(description = "ID univoco del prodotto", example = "1")
    private Long id;

    @Schema(description = "Codice univoco del prodotto", example = "PROD-001")
    private String codice;

    @Schema(description = "Nome del prodotto", example = "Notebook")
    private String nome;

    @Schema(description = "Descrizione del prodotto", example = "Notebook 16 GB RAM")
    private String descrizione;

    @Schema(description = "Prezzo unitario attuale", example = "899.90")
    private Double prezzo;

    @Schema(description = "Disponibilità all'acquisto", example = "true")
    private Boolean disponibile;
}
