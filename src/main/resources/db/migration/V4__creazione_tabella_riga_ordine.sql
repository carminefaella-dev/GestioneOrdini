CREATE TABLE riga_ordine (
    id BIGSERIAL PRIMARY KEY,
    prodotto_id BIGINT NOT NULL,
    quantita INTEGER NOT NULL,
    prezzo_unitario DOUBLE PRECISION NOT NULL,
    totale_riga DOUBLE PRECISION NOT NULL,
    ordine_id BIGINT NOT NULL,

    CONSTRAINT fk_riga_ordine_prodotto
     FOREIGN KEY (prodotto_id) REFERENCES prodotto (id),

    CONSTRAINT fk_riga_ordine_ordine
     FOREIGN KEY (ordine_id) REFERENCES ordine (id)
         ON DELETE CASCADE
);