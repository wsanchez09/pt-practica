package com.devsu.ms_clientes_movimientos.application.mapper;

import org.springframework.stereotype.Component;

import com.devsu.ms_clientes_movimientos.application.dto.MovimientoRequest;
import com.devsu.ms_clientes_movimientos.application.dto.MovimientoResponse;
import com.devsu.ms_clientes_movimientos.domain.entities.Movimiento;

@Component
public class MovimientoDtoMapper {

    public Movimiento toDomain(MovimientoRequest request){
        Movimiento movimiento = new Movimiento();
        movimiento.setCuentaId(request.cuentaId());
        movimiento.setFecha(request.fecha());
        movimiento.setTipoMovimiento(request.tipoMovimiento());
        movimiento.setValor(request.valor());
        // El saldo se calcula/asigna en el servicio según la cuenta
        return movimiento;
    }

    public MovimientoResponse toResponse(Movimiento movimiento){
        return new MovimientoResponse(
            movimiento.getId(),
            movimiento.getCuentaId(),
            movimiento.getFecha(),
            movimiento.getTipoMovimiento(),
            movimiento.getValor(),
            movimiento.getSaldo()
        );
    }
}
