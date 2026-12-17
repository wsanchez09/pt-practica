package com.devsu.ms_clientes_movimientos.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.devsu.ms_clientes_movimientos.domain.entities.Movimiento;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.entity.CuentaEntity;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.entity.MovimientoEntity;

@Component
public class MovimientoPersistenceMapper {

    public MovimientoEntity toEntity(Movimiento domain, CuentaEntity cuentaEntity) {
        if (domain == null) return null;

        MovimientoEntity entity = new MovimientoEntity();
        entity.setId(domain.getId());
        entity.setFecha(domain.getFecha());
        entity.setTipoMovimiento(domain.getTipoMovimiento());
        entity.setValor(domain.getValor());
        entity.setSaldo(domain.getSaldo());
        entity.setCuenta(cuentaEntity);
        return entity;
    }

    public Movimiento toDomain(MovimientoEntity entity){
        if (entity == null) return null;

        Movimiento domain = new Movimiento();
        domain.setId(entity.getId());
        domain.setFecha(entity.getFecha());
        domain.setTipoMovimiento(entity.getTipoMovimiento());
        domain.setValor(entity.getValor());
        domain.setSaldo(entity.getSaldo());
        domain.setCuentaId(entity.getCuenta().getId());
        
        return domain;
    }
}
