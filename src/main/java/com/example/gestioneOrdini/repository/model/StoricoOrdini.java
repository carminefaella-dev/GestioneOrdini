package com.example.gestioneOrdini.repository.model;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "storico_ordine")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StoricoOrdini {
    @Id
    private String id;

    @Indexed
    private Long ordineId;

    private String codiceOrdine;
    private String username;
    private String operazione;
    private String statoPrecedente;
    private String statoNuovo;
    private String descrizione;
    private LocalDateTime timestamp;
}
