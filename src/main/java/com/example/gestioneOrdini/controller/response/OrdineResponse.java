package com.example.gestioneOrdini.controller.response;

import com.example.gestioneOrdini.repository.model.StatoOrdine;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response con i dettagli dell'ordine")
public class OrdineResponse {
    @Schema(description = "ID univoco dell'ordine sul database", example = "1")
    private Long id;

    @Schema(description = "Codice univoco testuale generato dal sistema", example = "ORD-A1B2C3D4")
    private String codiceOrdine;

    @Schema(description = "Data e ora di creazione dell'ordine", example = "2026-12-03T14:30:00")
    private LocalDateTime dataOrdine;

    @Schema(description = "Nome del cliente", example = "Mario")
    private String nomeCliente;

    @Schema(description = "Cognome del cliente", example = "Rossi")
    private String cognomeCliente;

    @Schema(description = "Email di contatto del cliente", example = "mario.rossi@example.com")
    private String emailCliente;

    @Schema(description = "Telefono del cliente (facoltativo)", example = "+393331234567")
    private String telefonoCliente; // <-- Aggiunto

    @Schema(description = "Indirizzo di spedizione", example = "Via Roma 10")
    private String indirizzoSpedizione;

    @Schema(description = "Città di spedizione", example = "Milano")
    private String cittaSpedizione;

    @Schema(description = "Codice di Avviamento Postale", example = "20100")
    private String cap;

    @Schema(description = "Nome o descrizione del prodotto", example = "Laptop Gaming")
    private String prodotto;

    @Schema(description = "Quantità ordinata", example = "1")
    private Integer quantita;

    @Schema(description = "Prezzo unitario del prodotto", example = "1200.50")
    private Double prezzoUnitario;

    @Schema(description = "Totale calcolato (quantità x prezzo unitario)", example = "1200.50")
    private Double totale;

    @Schema(description = "Stato attuale dell'ordine", example = "RICEVUTO")
    private StatoOrdine stato;
}