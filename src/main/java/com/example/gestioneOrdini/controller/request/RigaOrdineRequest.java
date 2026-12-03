package com.example.gestioneOrdini.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Singola riga prodotto richiesta all'interno di un ordine")
public class RigaOrdineRequest {
    @NotNull(message = "L'ID del prodotto è obbligatorio")
    @Schema(description = "ID del prodotto da ordinare", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long prodottoId;

    @NotNull(message = "La quantità è obbligatoria")
    @Min(value = 1, message = "La quantità minima è 1")
    @Max(value = 999, message = "La quantità massima è 999")
    @Schema(description = "Quantità richiesta (tra 1 e 999)", example = "2",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer quantita;
}
