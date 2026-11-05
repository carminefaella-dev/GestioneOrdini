package com.example.esercitazione01.controller.response;

import com.example.esercitazione01.repository.model.StatoOrdine;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response per la registrazione di un nuovo ordine")
public class OrdineResponse {
    @Schema(
            description = "ID univoco dell'ordine sul database",
            example = "1"
    )
    private Long id;

    @Schema(
            description = "Codice univoco testuale generato dal sistema",
            example = "ORD-2023-XYZ"
    )
    private String codiceOrdine;

    @Schema(description = "Data e ora di creazione dell'ordine")
    private LocalDateTime dataOrdine;

    private String nomeCliente;
    private String cognomeCliente;
    private String emailCliente;
    private String indirizzoSpedizione;
    private String cittaSpedizione;
    private String cap;
    private String prodotto;
    private Integer quantita;
    private Double prezzoUnitario;

    @Schema(description = "Totale calcolato (quantità x prezzo unitario)", example = "1200.50")
    private Double totale;

    @Schema(description = "Stato attuale dell'ordine", example = "RICEVUTO")
    private StatoOrdine stato;
}
