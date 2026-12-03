package com.example.gestioneOrdini.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dati richiesti per l'inserimento di un prodotto")
public class ProdottoRequest {
    @NotBlank(message = "Il codice prodotto è obbligatorio")
    @Schema(description = "Codice univoco del prodotto", example = "PROD-001",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String codice;

    @NotBlank(message = "Il nome del prodotto è obbligatorio")
    @Schema(description = "Nome commerciale del prodotto", example = "Notebook",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String nome;

    @Schema(description = "Descrizione dettagliata del prodotto (facoltativa)", example = "Notebook 16 GB RAM")
    private String descrizione;

    @NotNull(message = "Il prezzo è obbligatorio")
    @Positive(message = "Il prezzo deve essere maggiore di zero")
    @Schema(description = "Prezzo unitario del prodotto", example = "899.90",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Double prezzo;

    @NotNull(message = "Lo stato di disponibilità è obbligatorio")
    @Schema(description = "Indica se il prodotto è acquistabile", example = "true",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Boolean disponibile;
}
