-- Init DB: clientes-personas (ms-clientes-personas)
DROP TABLE IF EXISTS clientes CASCADE;
DROP TABLE IF EXISTS personas CASCADE;

CREATE TABLE personas (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    genero CHAR(1),
    edad INTEGER,
    identificacion VARCHAR(50) NOT NULL,
    direccion VARCHAR(200),
    telefono VARCHAR(50)
);

CREATE TABLE clientes (
    persona_id BIGINT PRIMARY KEY,
    cliente_id BIGINT NOT NULL UNIQUE,
    contrasena VARCHAR(100) NOT NULL,
    estado BOOLEAN NOT NULL,
    CONSTRAINT fk_clientes_persona FOREIGN KEY (persona_id) REFERENCES personas(id)
);

-- Caso de uso 1: Creacion de usuarios
INSERT INTO personas (id, nombre, genero, edad, identificacion, direccion, telefono) VALUES
    (1, 'Jose Lema', 'M', 30, '0102030401', 'Otavalo sn y principal', '098254785'),
    (2, 'Marianela Montalvo', 'F', 28, '0102030402', 'Amazonas y NNUU', '097548965'),
    (3, 'Juan Osorio', 'M', 35, '0102030403', '13 junio y Equinoccial', '098874587');

INSERT INTO clientes (persona_id, cliente_id, contrasena, estado) VALUES
    (1, 1, '1234', TRUE),
    (2, 2, '5678', TRUE),
    (3, 3, '1245', TRUE);

-- Ajuste de secuencia
SELECT setval('personas_id_seq', (SELECT MAX(id) FROM personas));
