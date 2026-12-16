package com.devsu.ms_clientes_personas.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.devsu.ms_clientes_personas.domain.entities.Cliente;
import com.devsu.ms_clientes_personas.infrastructure.persistence.entity.ClienteEntity;

@Component
public class ClientePersistenceMapper {

    public ClienteEntity toEntity(Cliente domain){

        if (domain == null) return null;

        ClienteEntity entity = new ClienteEntity();
        entity.setId(domain.getId());
        entity.setNombre(domain.getNombre());
        entity.setGenero(domain.getGenero());
        entity.setEdad(domain.getEdad());
        entity.setIdentificacion(domain.getIdentificacion());
        entity.setDireccion(domain.getDireccion());
        entity.setTelefono(domain.getTelefono());

        entity.setClienteId(domain.getClienteId());
        entity.setContrasena(domain.getContrasena());
        entity.setEstado(domain.isEstado());

        return entity;
    }

    public Cliente toDomain(ClienteEntity entity){

        if (entity == null) return null;

        Cliente domain = new Cliente();
        domain.setId(entity.getClienteId());
        domain.setNombre(entity.getNombre());
        domain.setGenero(entity.getGenero());
        domain.setEdad(entity.getEdad());
        domain.setIdentificacion(entity.getIdentificacion());
        domain.setDireccion(entity.getDireccion());
        domain.setTelefono(entity.getTelefono());

        domain.setClienteId(entity.getClienteId());
        domain.setContrasena(entity.getContrasena());
        domain.setEstado(entity.isEstado());

        return domain;
    }
}
