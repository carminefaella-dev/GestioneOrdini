CREATE TABLE cliente (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    cognome VARCHAR(50) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    telefono VARCHAR(20),
    indirizzo VARCHAR(255) NOT NULL,
    citta VARCHAR(255) NOT NULL,
    cap VARCHAR(5) NOT NULL
);

ALTER TABLE ordine
    ADD COLUMN cliente_id BIGINT;

ALTER TABLE ordine
    ALTER COLUMN cliente_id SET NOT NULL;

ALTER TABLE ordine
    ADD CONSTRAINT fk_ordine_cliente
        FOREIGN KEY (cliente_id) REFERENCES cliente (id);