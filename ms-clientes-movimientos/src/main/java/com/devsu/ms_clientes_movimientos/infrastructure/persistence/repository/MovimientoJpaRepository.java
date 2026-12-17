package com.devsu.ms_clientes_movimientos.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsu.ms_clientes_movimientos.infrastructure.persistence.entity.MovimientoEntity;

public interface MovimientoJpaRepository extends JpaRepository<MovimientoEntity, Long>{}
