package com.devsu.ms_clientes_movimientos.infrastructure.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsu.ms_clientes_movimientos.infrastructure.persistence.entity.CuentaEntity;

public interface CuentaJpaRepository extends JpaRepository<CuentaEntity, Long> {
    boolean existsByNumeroCuenta(String numeroCuenta);
    List<CuentaEntity> findByClienteId(Long clienteId);
}
