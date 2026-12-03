CREATE TABLE prodotto (
    id BIGSERIAL PRIMARY KEY,
    codice VARCHAR(255) NOT NULL UNIQUE,
    nome VARCHAR(255) NOT NULL,
    descrizione TEXT,
    prezzo DOUBLE PRECISION NOT NULL,
    disponibile BOOLEAN NOT NULL
);