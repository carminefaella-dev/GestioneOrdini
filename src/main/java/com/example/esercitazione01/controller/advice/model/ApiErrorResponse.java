package com.example.esercitazione01.controller.advice.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Modello uniforme per le risposte di errore dell'API")
public class ApiErrorResponse {
    @Schema(
            description = "Data e ora in cui si è verificato l'errore"
    )
    private LocalDateTime timestamp;

    @Schema(
            description = "Codice di stato HTTP",
            example = "404"
    )
    private int status;

    @Schema(
            description = "Descrizione breve dell'errore HTTP",
            example = "Not Found"
    )
    private String error;

    @Schema(
            description = "Messaggio descrittivo e leggibile per l'utente, senza dettagli tecnici",
            example = "L'ordine con ID 1 non è stato trovato"
    )
    private String message;
}