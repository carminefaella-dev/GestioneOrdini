package com.example.esercitazione01.repository.model;

import lombok.Getter;

@Getter
public enum StatoOrdine {
    RICEVUTO("Ricevuto"),
    IN_LAVORAZIONE("In Lavorazione"),
    SPEDITO("Spedito"),
    ANNULLATO("Annullato");

    private final String descrizione;

    StatoOrdine(String descrizione) {
        this.descrizione = descrizione;
    }

    public static StatoOrdine fromString(String value) {
        if (value == null) return null;
        try {
            return StatoOrdine.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public boolean canTransitionTo(StatoOrdine nuovoStato) {
        if (nuovoStato == null) {
            return false;
        }

        return switch (this) {
            case RICEVUTO -> nuovoStato == IN_LAVORAZIONE || nuovoStato == ANNULLATO;
            case IN_LAVORAZIONE -> nuovoStato == SPEDITO || nuovoStato == ANNULLATO;
            case SPEDITO, ANNULLATO -> false;
        };
    }
}
