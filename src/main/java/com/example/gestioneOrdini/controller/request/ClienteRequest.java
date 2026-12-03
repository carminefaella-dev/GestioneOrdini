package com.example.gestioneOrdini.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dati richiesti per la registrazione o aggiornamento di un cliente")
public class ClienteRequest {
    @NotBlank(message = "Il nome del cliente è obbligatorio")
    @Size(min = 2, max = 50, message = "Il nome deve avere tra 2 e 50 caratteri")
    @Schema(description = "Nome del cliente", example = "Mario", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nome;

    @NotBlank(message = "Il cognome del cliente è obbligatorio")
    @Size(min = 2, max = 50, message = "Il cognome deve avere tra 2 e 50 caratteri")
    @Schema(description = "Cognome del cliente", example = "Rossi", requiredMode = Schema.RequiredMode.REQUIRED)
    private String cognome;

    @NotBlank(message = "L'email è obbligatoria")
    @Email(message = "Formato email non valido")
    @Schema(description = "Email univoca del cliente", example = "mario.rossi@email.it",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @Size(max = 20, message = "Il telefono non può superare i 20 caratteri")
    @Schema(description = "Numero di telefono (facoltativo)", example = "3331234567")
    private String telefono;

    @NotBlank(message = "L'indirizzo è obbligatorio")
    @Schema(description = "Indirizzo di spedizione", example = "Via Roma 10",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String indirizzo;

    @NotBlank(message = "La città è obbligatoria")
    @Schema(description = "Città di residenza/spedizione", example = "Milano",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String citta;

    @NotBlank(message = "Il CAP è obbligatorio")
    @Pattern(regexp = "^\\d{5}$", message = "Il CAP deve essere composto da esattamente 5 cifre")
    @Schema(description = "Codice di Avviamento Postale (5 cifre)", example = "20100",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String cap;
}
