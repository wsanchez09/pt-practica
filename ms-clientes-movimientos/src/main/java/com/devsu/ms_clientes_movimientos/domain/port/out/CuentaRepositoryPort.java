package com.devsu.ms_clientes_movimientos.domain.port.out;

import java.util.List;
import java.util.Optional;

import com.devsu.ms_clientes_movimientos.domain.entities.Cuenta;

public interface CuentaRepositoryPort {

    Cuenta save(Cuenta cuenta);
    Optional<Cuenta> findById(Long id);
    List<Cuenta> findAll();
    List<Cuenta> findByClienteId(Long clienteId);
    boolean existsByNumeroCuenta(String numeroCuenta);

}
