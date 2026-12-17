package com.devsu.ms_clientes_movimientos.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.devsu.ms_clientes_movimientos.domain.entities.Cuenta;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.entity.CuentaEntity;

@Component
public class CuentaPersistenceMapper {

    public CuentaEntity toEntity(Cuenta domain) {
        if (domain == null) return null;

        CuentaEntity entity = new CuentaEntity();
        entity.setId(domain.getId());
        entity.setNumeroCuenta(domain.getNumeroCuenta());
        entity.setTipoCuenta(domain.getTipoCuenta());
        entity.setSaldoInicial(domain.getSaldoInicial());
        entity.setSaldoDisponible(domain.getSaldoDisponible());
        entity.setEstado(domain.getEstado());
        entity.setClienteId(domain.getClienteId());
        return entity;
    }

    public Cuenta toDomain(CuentaEntity entity) {
        if (entity == null) return null;

        Cuenta domain = new Cuenta();
        domain.setId(entity.getId());
        domain.setNumeroCuenta(entity.getNumeroCuenta());
        domain.setTipoCuenta(entity.getTipoCuenta());
        domain.setSaldoInicial(entity.getSaldoInicial());
        domain.setSaldoDisponible(entity.getSaldoDisponible());
        domain.setEstado(entity.getEstado());
        domain.setClienteId(entity.getClienteId());

        return domain;
    }
}
