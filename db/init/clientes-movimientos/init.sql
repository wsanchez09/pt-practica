-- Init DB: clientes-movimientos (ms-clientes-movimientos)
DROP TABLE IF EXISTS movimientos CASCADE;
DROP TABLE IF EXISTS cuentas CASCADE;
DROP TABLE IF EXISTS clientes_replica CASCADE;

CREATE TABLE cuentas (
    id BIGSERIAL PRIMARY KEY,
    numero_cuenta VARCHAR(50) NOT NULL UNIQUE,
    tipo_cuenta VARCHAR(50) NOT NULL,
    saldo_inicial NUMERIC(19,2) NOT NULL,
    saldo_disponible NUMERIC(19,2) NOT NULL,
    estado BOOLEAN NOT NULL,
    cliente_id BIGINT NOT NULL
);

CREATE TABLE movimientos (
    id BIGSERIAL PRIMARY KEY,
    fecha DATE NOT NULL,
    tipo_movimiento VARCHAR(100) NOT NULL,
    valor NUMERIC(19,2) NOT NULL,
    saldo NUMERIC(19,2) NOT NULL,
    cuenta_id BIGINT NOT NULL,
    CONSTRAINT fk_movimientos_cuenta FOREIGN KEY (cuenta_id) REFERENCES cuentas(id)
);

-- Replica local de clientes (sincronizada por evento asincrono desde ms-clientes-personas)
CREATE TABLE clientes_replica (
    id BIGSERIAL PRIMARY KEY,
    cliente_id BIGINT NOT NULL UNIQUE,
    nombre VARCHAR(150) NOT NULL,
    identificacion VARCHAR(50),
    estado BOOLEAN
);

-- Replica de clientes para soporte de reportes (caso de uso 5)
INSERT INTO clientes_replica (id, cliente_id, nombre, identificacion, estado) VALUES
    (1, 1, 'Jose Lema', '0102030401', TRUE),
    (2, 2, 'Marianela Montalvo', '0102030402', TRUE),
    (3, 3, 'Juan Osorio', '0102030403', TRUE);

-- Caso de uso 2: Creacion de cuentas de usuario
INSERT INTO cuentas (id, numero_cuenta, tipo_cuenta, saldo_inicial, saldo_disponible, estado, cliente_id) VALUES
    (1, '478758', 'Ahorros', 2000.00, 2000.00, TRUE, 1),
    (2, '225487', 'Corriente', 100.00, 100.00, TRUE, 2),
    (3, '495878', 'Ahorros', 0.00, 0.00, TRUE, 3),
    (4, '496825', 'Ahorros', 540.00, 540.00, TRUE, 2);

-- Caso de uso 3: Nueva cuenta corriente para Jose Lema
INSERT INTO cuentas (id, numero_cuenta, tipo_cuenta, saldo_inicial, saldo_disponible, estado, cliente_id) VALUES
    (5, '585545', 'Corriente', 1000.00, 1000.00, TRUE, 1);

-- Caso de uso 4: Movimientos (saldo disponible refleja el saldo despues del movimiento)
-- 478758 (Ahorros, Jose Lema): retiro 575 -> saldo 1425
INSERT INTO movimientos (id, fecha, tipo_movimiento, valor, saldo, cuenta_id) VALUES
    (1, '2022-02-10', 'Retiro', -575.00, 1425.00, 1);

-- 225487 (Corriente, Marianela Montalvo): deposito 600 -> saldo 700 (caso 5)
INSERT INTO movimientos (id, fecha, tipo_movimiento, valor, saldo, cuenta_id) VALUES
    (2, '2022-02-10', 'Deposito', 600.00, 700.00, 2);

-- 495878 (Ahorros, Juan Osorio): deposito 150 -> saldo 150
INSERT INTO movimientos (id, fecha, tipo_movimiento, valor, saldo, cuenta_id) VALUES
    (3, '2022-02-08', 'Deposito', 150.00, 150.00, 3);

-- 496825 (Ahorros, Marianela Montalvo): retiro 540 -> saldo 0 (caso 5)
INSERT INTO movimientos (id, fecha, tipo_movimiento, valor, saldo, cuenta_id) VALUES
    (4, '2022-02-08', 'Retiro', -540.00, 0.00, 4);

-- Ajuste de secuencias
SELECT setval('cuentas_id_seq', (SELECT MAX(id) FROM cuentas));
SELECT setval('movimientos_id_seq', (SELECT MAX(id) FROM movimientos));
SELECT setval('clientes_replica_id_seq', (SELECT MAX(id) FROM clientes_replica));
