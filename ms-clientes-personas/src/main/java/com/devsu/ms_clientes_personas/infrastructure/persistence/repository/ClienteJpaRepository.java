package com.devsu.ms_clientes_personas.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsu.ms_clientes_personas.infrastructure.persistence.entity.ClienteEntity;



public interface ClienteJpaRepository extends JpaRepository<ClienteEntity, Long> {

    boolean existsByIdentificacion(String identificacion);

    boolean existsByClienteId(String clienteId);
}
