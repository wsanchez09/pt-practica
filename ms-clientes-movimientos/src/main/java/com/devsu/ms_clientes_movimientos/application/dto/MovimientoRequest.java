package com.devsu.ms_clientes_movimientos.application.dto;

import java.time.LocalDate;
import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MovimientoRequest(
    @NotNull(message = "La cuentaId es obligatoria")
    Long cuentaId,

    @NotNull(message = "La fecha es obligatoria")
    LocalDate fecha,

    @NotBlank(message = "El tipo de movimiento es obligatorio")
    String tipoMovimiento,

    @NotNull(message = "El valor es obligatorio")
    BigDecimal valor
) {}
