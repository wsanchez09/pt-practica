package com.devsu.ms_clientes_movimientos.infrastructure.persistence.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsu.ms_clientes_movimientos.infrastructure.persistence.entity.ClienteReplicaEntity;

public interface ClienteReplicaJpaRepository extends JpaRepository<ClienteReplicaEntity, Long> {
    Optional<ClienteReplicaEntity> findByClienteId(Long clienteId);
}
