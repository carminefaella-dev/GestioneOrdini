package com.example.esercitazione01.controller.request;

import com.example.esercitazione01.repository.model.StatoOrdine;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Request per l'aggiornamento dello stato di un ordine")
public class AggiornaStatoOrdineRequest {
    @NotNull(message = "Il nuovo stato è obbligatorio")
    @Schema(
            description = "Il nuovo stato da assegnare all'ordine",
            example = "IN_LAVORAZIONE",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String nuovoStato;
}
