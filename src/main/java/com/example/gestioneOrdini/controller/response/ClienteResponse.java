package com.example.gestioneOrdini.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dettagli completi di un cliente")
public class ClienteResponse {
    @Schema(description = "ID univoco del cliente", example = "1")
    private Long id;

    @Schema(description = "Nome del cliente", example = "Mario")
    private String nome;

    @Schema(description = "Cognome del cliente", example = "Rossi")
    private String cognome;

    @Schema(description = "Email di contatto", example = "mario.rossi@email.it")
    private String email;

    @Schema(description = "Numero di telefono", example = "3331234567")
    private String telefono;

    @Schema(description = "Indirizzo", example = "Via Roma 10")
    private String indirizzo;

    @Schema(description = "Città", example = "Milano")
    private String citta;

    @Schema(description = "Codice di Avviamento Postale", example = "20100")
    private String cap;
}
