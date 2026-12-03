package com.example.gestioneOrdini.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dettaglio di una singola riga d'ordine")
public class RigaOrdineResponse {
    @Schema(description = "ID del prodotto ordinato", example = "1")
    private Long prodottoId;

    @Schema(description = "Nome del prodotto", example = "Notebook")
    private String nome;

    @Schema(description = "Quantità ordinata", example = "2")
    private Integer quantita;

    @Schema(description = "Prezzo unitario fotografato al momento dell'acquisto", example = "899.90")
    private Double prezzoUnitario;

    @Schema(description = "Importo totale della riga (prezzoUnitario * quantita)", example = "1799.80")
    private Double totaleRiga;
}
