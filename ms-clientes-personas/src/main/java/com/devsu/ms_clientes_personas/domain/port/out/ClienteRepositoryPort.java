package com.devsu.ms_clientes_personas.domain.port.out;

import java.util.List;
import java.util.Optional;

import com.devsu.ms_clientes_personas.domain.entities.Cliente;

public interface ClienteRepositoryPort {

    Cliente save (Cliente cliente);
    Optional<Cliente> findById(Long id);
    List<Cliente> findAll();
    void deleteById(Long id);
    boolean existByIdentificacion(String identificacion);
    boolean existsByClienteId(String clienteId);
    
}
