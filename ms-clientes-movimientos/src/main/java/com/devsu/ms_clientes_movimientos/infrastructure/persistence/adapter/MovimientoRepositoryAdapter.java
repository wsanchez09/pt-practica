package com.devsu.ms_clientes_movimientos.infrastructure.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.devsu.ms_clientes_movimientos.domain.entities.Movimiento;
import com.devsu.ms_clientes_movimientos.domain.exception.CuentaNotFoundException;
import com.devsu.ms_clientes_movimientos.domain.port.out.MovimientoRepositoryPort;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.entity.CuentaEntity;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.entity.MovimientoEntity;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.mapper.MovimientoPersistenceMapper;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.repository.CuentaJpaRepository;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.repository.MovimientoJpaRepository;

@Component
public class MovimientoRepositoryAdapter implements MovimientoRepositoryPort {

    private final MovimientoJpaRepository movimientoJpaRepository;
    private final CuentaJpaRepository cuentaJpaRepository;
    private final MovimientoPersistenceMapper mapper;

    //Constructor
    public MovimientoRepositoryAdapter(MovimientoJpaRepository movimientoJpaRepository,
            CuentaJpaRepository cuentaJpaRepository, MovimientoPersistenceMapper mapper) {
        this.movimientoJpaRepository = movimientoJpaRepository;
        this.cuentaJpaRepository = cuentaJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Movimiento save(Movimiento movimiento){
        CuentaEntity cuentaEntity = cuentaJpaRepository.findById(movimiento.getCuentaId()).orElseThrow(()-> new CuentaNotFoundException(movimiento.getCuentaId()));

        MovimientoEntity entity = mapper.toEntity(movimiento, cuentaEntity);
        MovimientoEntity saved = movimientoJpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Movimiento> findById(Long id){
        return movimientoJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Movimiento> findAll() {
        return movimientoJpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Movimiento> findByCuentaIdAndFechaBetween(Long cuentaId, java.time.LocalDate fechaInicio, java.time.LocalDate fechaFin) {
        return movimientoJpaRepository.findByCuenta_IdAndFechaBetween(cuentaId, fechaInicio, fechaFin)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    
}
