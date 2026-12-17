package com.devsu.ms_clientes_movimientos.infrastructure.persistence.adapter;

import org.springframework.stereotype.Component;

import com.devsu.ms_clientes_movimientos.domain.entities.Cuenta;
import com.devsu.ms_clientes_movimientos.domain.port.out.CuentaRepositoryPort;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.entity.CuentaEntity;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.mapper.CuentaPersistenceMapper;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.repository.CuentaJpaRepository;

import java.util.List;
import java.util.Optional;

@Component
public class CuentaRepositoryAdapter implements CuentaRepositoryPort {
    
    private final CuentaJpaRepository jpaRepository;
    private final CuentaPersistenceMapper mapper;

    //Constructor
    public CuentaRepositoryAdapter(CuentaJpaRepository jpaRepository, CuentaPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Cuenta save(Cuenta cuenta){
        CuentaEntity entity = mapper.toEntity(cuenta);
        CuentaEntity saved = jpaRepository.save(entity);
        return  mapper.toDomain(saved);
    }

    @Override
    public Optional<Cuenta> findById(Long id){
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Cuenta> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Cuenta> findByClienteId(Long clienteId) {
        return jpaRepository.findByClienteId(clienteId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public boolean  existsByNumeroCuenta(String numeroCuenta) {
        return jpaRepository.existsByNumeroCuenta(numeroCuenta);
    }
    
}
