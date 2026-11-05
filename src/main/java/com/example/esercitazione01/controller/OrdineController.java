package com.example.esercitazione01.controller;

import com.example.esercitazione01.controller.request.AggiornaStatoOrdineRequest;
import com.example.esercitazione01.controller.request.OrdineRequest;
import com.example.esercitazione01.controller.response.OrdineResponse;
import com.example.esercitazione01.repository.model.StatoOrdine;
import com.example.esercitazione01.service.OrdineService;
import com.example.esercitazione01.service.dto.StatisticaStatoDTO;
import com.example.esercitazione01.service.dto.request.OrdineRequestDTO;
import com.example.esercitazione01.service.dto.response.OrdineResponseDTO;
import com.example.esercitazione01.service.mapper.OrdineMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ordini")
@Slf4j
@Tag(
        name = "Ordini",
        description = "API per la registrazione, consultazione e gestione degli ordini"
)
public class OrdineController {
    private final OrdineService ordineService;
    private final OrdineMapper mapper;

    @Operation(
            summary = "Registra un nuovo ordine",
            description = "Crea un nuovo ordine a sistema e ne calcola il totale in base a quantità e prezzo unitario"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Ordine creato con successo",
                    content = @Content(schema = @Schema(implementation = OrdineResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Dati di input non validi",
                    content = @Content
            )
    })
    @PostMapping
    public ResponseEntity<OrdineResponse> creaOrdine(@Valid @RequestBody OrdineRequest request) {
        log.info("RICEVUTA REQUEST - POST /api/ordini: {}", request);

        OrdineRequestDTO requestDTO = mapper.toServiceDto(request);
        OrdineResponseDTO responseDTO = ordineService.creaOrdine(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toControllerResponse(responseDTO));
    }

    @Operation(
            summary = "Recupera dettaglio ordine",
            description = "Restituisce tutte le informazioni di un singolo ordine ricercato per ID"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Ordine trovato",
                    content = @Content(schema = @Schema(implementation = OrdineResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Ordine non trovato",
                    content = @Content
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<OrdineResponse> getOrdineById(
            @Parameter(description = "ID univoco dell'ordine", required = true) @PathVariable Long id) {
        log.info("RICEVUTA REQUEST - GET /api/ordini/{}", id);

        OrdineResponseDTO responseDTO = ordineService.getOrdineById(id);

        return ResponseEntity.ok(mapper.toControllerResponse(responseDTO));
    }

    @Operation(
            summary = "Elenca ordini",
            description = "Restituisce la lista di tutti gli ordini. È possibile filtrare per stato"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista ordini recuperata con successo"
            )
    })
    @GetMapping
    public ResponseEntity<List<OrdineResponse>> getOrdini(
            @Parameter(description = "Filtro facoltativo per stato dell'ordine") @RequestParam(required = false) StatoOrdine stato) {
        log.info("RICEVUTA REQUEST - GET /api/ordini con parametro stato={}", stato);

        List<OrdineResponseDTO> ordiniDTO = ordineService.getOrdini(stato);

        List<OrdineResponse> responseList = ordiniDTO.stream()
                .map(mapper::toControllerResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseList);
    }

    @Operation(
            summary = "Aggiorna stato ordine",
            description = "Aggiorna lo stato di un ordine esistente, verificando che la transizione sia consentita"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Stato aggiornato con successo",
                    content = @Content(schema = @Schema(implementation = OrdineResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Dati in input non validi",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Ordine non trovato",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Transizione di stato non consentita",
                    content = @Content
            )
    })
    @PatchMapping("/{id}/stato")
    public ResponseEntity<OrdineResponse> aggiornaStato(
            @Parameter(description = "ID univoco dell'ordine", required = true) @PathVariable Long id,
            @Valid @RequestBody AggiornaStatoOrdineRequest request) {
        log.info("RICEVUTA REQUEST - PATCH /api/ordini/{}/stato - Nuovo stato: {}", id, request.getNuovoStato());

        OrdineResponseDTO responseDTO = ordineService.aggiornaStatoOrdine(id, request.getNuovoStato());

        return ResponseEntity.ok(mapper.toControllerResponse(responseDTO));
    }

    @Operation(
            summary = "Statistiche ordini per stato",
            description = "Restituisce il conteggio del numero di ordini raggruppati per ogni stato"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Statistiche recuperate con successo"
            )
    })
    @GetMapping("/statistiche/stato")
    public ResponseEntity<List<StatisticaStatoDTO>> getStatisticheStato() {
        log.info("RICEVUTA REQUEST - GET /api/ordini/statistiche/stato");
        return ResponseEntity.ok(ordineService.getStatisticheStato());
    }
}
