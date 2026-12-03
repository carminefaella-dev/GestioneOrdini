package com.example.gestioneOrdini.service.dto.request;

import lombok.Data;

@Data
public class OrdineRequestDTO {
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
}
