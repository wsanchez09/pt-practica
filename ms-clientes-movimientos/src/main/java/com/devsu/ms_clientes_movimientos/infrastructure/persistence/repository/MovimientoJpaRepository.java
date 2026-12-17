package com.devsu.ms_clientes_movimientos.infrastructure.persistence.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsu.ms_clientes_movimientos.infrastructure.persistence.entity.MovimientoEntity;

public interface MovimientoJpaRepository extends JpaRepository<MovimientoEntity, Long>{
    List<MovimientoEntity> findByCuenta_IdAndFechaBetween(Long cuentaId, LocalDate fechaInicio, LocalDate fechaFin);
}
