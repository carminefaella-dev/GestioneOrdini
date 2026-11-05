package com.example.esercitazione01.service.dto;

import com.example.esercitazione01.repository.model.StatoOrdine;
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
