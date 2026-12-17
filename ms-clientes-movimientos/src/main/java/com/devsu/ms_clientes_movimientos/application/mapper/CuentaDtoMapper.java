package com.devsu.ms_clientes_movimientos.application.mapper;

import org.springframework.stereotype.Component;

import com.devsu.ms_clientes_movimientos.application.dto.CuentaRequest;
import com.devsu.ms_clientes_movimientos.application.dto.CuentaResponse;
import com.devsu.ms_clientes_movimientos.domain.entities.Cuenta;

@Component
public class CuentaDtoMapper {

    public Cuenta toDomain(CuentaRequest request) {
        Cuenta cuenta = new Cuenta();
        cuenta.setNumeroCuenta(request.numeroCuenta());
        cuenta.setTipoCuenta(request.tipoCuenta());
        cuenta.setSaldoInicial(request.saldoInicial());
        cuenta.setEstado(request.estado());
        cuenta.setClienteId(request.clienteId());
        // saldoDisponible lo vamos a definir en el servicio al crear
        return cuenta;
    }

    public CuentaResponse toResponse(Cuenta cuenta) {
        return new CuentaResponse(
                cuenta.getId(), cuenta.getNumeroCuenta(), cuenta.getTipoCuenta(), cuenta.getSaldoInicial(),
                cuenta.getSaldoDisponible(), cuenta.getEstado(), cuenta.getClienteId());
    }
}
