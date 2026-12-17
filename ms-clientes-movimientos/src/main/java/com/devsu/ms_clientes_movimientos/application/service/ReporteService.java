package com.devsu.ms_clientes_movimientos.application.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsu.ms_clientes_movimientos.application.dto.EstadoCuentaReporteResponse;
import com.devsu.ms_clientes_movimientos.domain.entities.Cuenta;
import com.devsu.ms_clientes_movimientos.domain.entities.Movimiento;
import com.devsu.ms_clientes_movimientos.domain.port.out.CuentaRepositoryPort;
import com.devsu.ms_clientes_movimientos.domain.port.out.MovimientoRepositoryPort;

@Service
public class ReporteService {

    private final CuentaRepositoryPort cuentaRepositoryPort;
    private final MovimientoRepositoryPort movimientoRepositoryPort;
    private final ClienteNombreResolver clienteNombreResolver;

    public ReporteService(CuentaRepositoryPort cuentaRepositoryPort,
            MovimientoRepositoryPort movimientoRepositoryPort,
            ClienteNombreResolver clienteNombreResolver) {
        this.cuentaRepositoryPort = cuentaRepositoryPort;
        this.movimientoRepositoryPort = movimientoRepositoryPort;
        this.clienteNombreResolver = clienteNombreResolver;
    }

    @Transactional(readOnly = true)
    public List<EstadoCuentaReporteResponse> generarEstadoCuenta(Long clienteId, LocalDate fechaInicio, LocalDate fechaFin) {
        if (clienteId == null) {
            throw new IllegalArgumentException("El parametro cliente es obligatorio");
        }
        if (fechaInicio == null || fechaFin == null) {
            throw new IllegalArgumentException("Los parametros fechaInicio y fechaFin son obligatorios");
        }
        if (fechaInicio.isAfter(fechaFin)) {
            throw new IllegalArgumentException("fechaInicio no puede ser mayor a fechaFin");
        }

        List<Cuenta> cuentas = cuentaRepositoryPort.findByClienteId(clienteId);
        String nombreCliente = clienteNombreResolver.resolverNombre(clienteId);

        List<EstadoCuentaReporteResponse> reporte = new ArrayList<>();
        for (Cuenta cuenta : cuentas) {
            List<Movimiento> movimientos = movimientoRepositoryPort.findByCuentaIdAndFechaBetween(
                    cuenta.getId(), fechaInicio, fechaFin);
            for (Movimiento movimiento : movimientos) {
                reporte.add(new EstadoCuentaReporteResponse(
                        movimiento.getFecha(),
                        nombreCliente,
                        cuenta.getNumeroCuenta(),
                        cuenta.getTipoCuenta(),
                        cuenta.getSaldoInicial(),
                        cuenta.getEstado(),
                        movimiento.getValor(),
                        movimiento.getSaldo()));
            }
        }

        reporte.sort(Comparator
                .comparing((@NonNull EstadoCuentaReporteResponse response) -> response.fecha(),
                        Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparing((@NonNull EstadoCuentaReporteResponse response) -> response.numeroCuenta(),
                        Comparator.nullsLast(Comparator.naturalOrder())));
        return reporte;
    }
}
