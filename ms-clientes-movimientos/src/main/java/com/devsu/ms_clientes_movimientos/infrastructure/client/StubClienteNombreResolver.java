package com.devsu.ms_clientes_movimientos.infrastructure.client;

import org.springframework.stereotype.Component;

import com.devsu.ms_clientes_movimientos.application.service.ClienteNombreResolver;

/**
 * Stub temporal. Se reemplaza por una replica local alimentada por eventos (Prioridad 4).
 */
@Component
public class StubClienteNombreResolver implements ClienteNombreResolver {

    @Override
    public String resolverNombre(Long clienteId) {
        if (clienteId == null) {
            return null;
        }
        return "Cliente " + clienteId;
    }
}
