package com.devsu.ms_clientes_movimientos.application.dto;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public record EstadoCuentaReporteResponse(
    @JsonProperty("Fecha")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "d/M/yyyy")
    java.time.LocalDate fecha,

    @JsonProperty("Cliente")
    String cliente,

    @JsonProperty("Numero Cuenta")
    String numeroCuenta,

    @JsonProperty("Tipo")
    String tipo,

    @JsonProperty("Saldo Inicial")
    BigDecimal saldoInicial,

    @JsonProperty("Estado")
    Boolean estado,

    @JsonProperty("Movimiento")
    BigDecimal movimiento,

    @JsonProperty("Saldo Disponible")
    BigDecimal saldoDisponible
) {}
