package com.example.gestioneOrdini.service.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class StoricoOrdiniResponseDTO {
    private String id;
    private Long ordineId;
    private String codiceOrdine;
    private String username;
    private String operazione;
    private String statoPrecedente;
    private String statoNuovo;
    private String descrizione;
    private LocalDateTime timestamp;
}
