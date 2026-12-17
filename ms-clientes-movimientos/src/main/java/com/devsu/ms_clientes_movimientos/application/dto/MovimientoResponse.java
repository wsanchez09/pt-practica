package com.devsu.ms_clientes_movimientos.application.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MovimientoResponse(
    Long id,
    Long cuentaId,
    LocalDate fecha,
    String tipoMovimiento,
    BigDecimal valor,
    BigDecimal saldo
) {}
