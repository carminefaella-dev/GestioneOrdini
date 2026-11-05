package com.example.esercitazione01.service.dto.response;

import com.example.esercitazione01.repository.model.StatoOrdine;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrdineResponseDTO {
    private Long id;
    private String codiceOrdine;
    private LocalDateTime dataOrdine;
    private String nomeCliente;
    private String cognomeCliente;
    private String emailCliente;
    private String telefonoCliente;
    private String indirizzoSpedizione;
    private String cittaSpedizione;
    private String cap;
    private String prodotto;
    private Integer quantita;
    private Double prezzoUnitario;
    private Double totale;
    private StatoOrdine stato;
}
