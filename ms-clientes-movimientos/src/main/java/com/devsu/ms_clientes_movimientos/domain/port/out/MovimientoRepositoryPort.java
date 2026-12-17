package com.devsu.ms_clientes_movimientos.domain.port.out;

import java.util.List;
import java.util.Optional;

import com.devsu.ms_clientes_movimientos.domain.entities.Movimiento;

public interface MovimientoRepositoryPort {

    Movimiento save(Movimiento moviemiento);
    Optional<Movimiento> findById(Long id);
    List<Movimiento> findAll();
    
}
