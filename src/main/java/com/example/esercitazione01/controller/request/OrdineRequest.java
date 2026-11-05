package com.example.esercitazione01.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request di richiesta per la registrazione di un nuovo ordine")
public class OrdineRequest {
    @NotBlank(message = "Il nome del cliente è obbligatorio")
    @Size(min = 2, max= 50, message = "Il nome deve avere tra 2 e 50 caratteri")
    @Schema(
            description = "Nome del cliente",
            example = "Mario",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String nomeCliente;

    @NotBlank(message = "Il cognome del cliente è obbligatorio")
    @Size(min = 2, max = 50, message = "Il cognome deve avere tra 2 e 50 caratteri")
    @Schema(
            description = "Cognome del cliente",
            example = "Rossi",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String cognomeCliente;

    @NotBlank(message = "L'email è obbligatoria")
    @Email(message = "Formato email non valido")
    @Size(max = 100, message = "L'email non può superare i 100 caratteri")
    @Schema(
            description = "Email di contatto del cliente",
            example = "mario.rossi@example.com",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String emailCliente;

    @Size(max = 20, message = "Il telefono non può superare i 20 caratteri")
    @Schema(
            description = "Telefono del cliente (facoltativo)",
            example = "+393331234567"
    )
    private String telefonoCliente;

    @NotBlank(message = "L'indirizzo di spedizione è obbligatorio")
    @Size(min = 5, max = 120, message = "L'indirizzo deve avere tra 5 e 120 caratteri")
    @Schema(
            description = "Indirizzo di spedizione",
            example = "Via Roma 10",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String indirizzoSpedizione;

    @NotBlank(message = "La città è obbligatoria")
    @Size(min = 2, max = 50, message = "La città deve avere tra 2 e 50 caratteri")
    @Schema(
            description = "Città di spedizione",
            example = "Milano",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String cittaSpedizione;

    @NotBlank(message = "Il CAP è obbligatorio")
    @Pattern(regexp = "^\\d{5}$", message = "Il CAP deve essere composto da esattamente 5 cifre")
    @Schema(
            description = "Codice di Avviamento Postale",
            example = "20100",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String cap;

    @NotBlank(message = "Il prodotto è obbligatorio")
    @Size(min = 2, max = 80, message = "Il prodotto deve avere tra 2 e 80 caratteri")
    @Schema(
            description = "Nome o descrizione del prodotto",
            example = "Laptop Gaming",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String prodotto;

    @NotNull(message = "La quantità è obbligatoria")
    @Min(value = 1, message = "La quantità minima ordinabile è 1")
    @Max(value = 999, message = "La quantità massima ordinabile è 999")
    @Schema(
            description = "Quantità ordinata",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer quantita;

    @NotNull(message = "Il prezzo unitario è obbligatorio")
    @Positive(message = "Il prezzo unitario deve essere maggiore di zero")
    @Schema(
            description = "Prezzo unitario del prodotto",
            example = "1200.50",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Double prezzoUnitario;
}
