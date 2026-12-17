package com.devsu.ms_clientes_movimientos.application.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CuentaRequest(
    @NotBlank(message = "El numero de cuenta es obligatorio")
    String numeroCuenta,

    @NotBlank(message = "El tipo de cuenta es obligatorio")
    String tipoCuenta,

    @NotNull(message = "El saldo inicial es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El saldo inicial no puede ser negativo")
    BigDecimal saldoInicial,

    @NotNull(message = "El estado es obligatorio")
    Boolean estado,

    @NotNull(message = "El clienteId es obligatorio")
    Long clienteId
) {}
