package com.example.gestioneOrdini.service.dto;

import com.example.gestioneOrdini.repository.model.StatoOrdine;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatisticaStatoDTO {
    private StatoOrdine stato;
    private Long numeroOrdini;
}
