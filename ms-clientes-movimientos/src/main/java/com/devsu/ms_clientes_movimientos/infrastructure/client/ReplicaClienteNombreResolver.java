package com.devsu.ms_clientes_movimientos.infrastructure.client;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.devsu.ms_clientes_movimientos.application.service.ClienteNombreResolver;
import com.devsu.ms_clientes_movimientos.infrastructure.persistence.repository.ClienteReplicaJpaRepository;

@Component
@Primary
public class ReplicaClienteNombreResolver implements ClienteNombreResolver {

    private final ClienteReplicaJpaRepository clienteReplicaJpaRepository;

    public ReplicaClienteNombreResolver(ClienteReplicaJpaRepository clienteReplicaJpaRepository) {
        this.clienteReplicaJpaRepository = clienteReplicaJpaRepository;
    }

    @Override
    public String resolverNombre(Long clienteId) {
        if (clienteId == null) {
            return null;
        }
        return clienteReplicaJpaRepository.findByClienteId(clienteId)
                .map(entity -> entity.getNombre())
                .filter(nombre -> nombre != null && !nombre.isBlank())
                .orElse("Cliente " + clienteId);
    }
}
