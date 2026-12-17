package com.devsu.ms_clientes_movimientos.infrastructure.messaging;

public record ClienteEvent(
    Long clienteId,
    String nombre,
    String identificacion,
    Boolean estado,
    String tipoEvento
) {}
