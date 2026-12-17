package com.devsu.ms_clientes_personas.application.mapper;

import com.devsu.ms_clientes_personas.application.dto.ClienteRequest;
import com.devsu.ms_clientes_personas.application.dto.ClienteResponse;
import com.devsu.ms_clientes_personas.domain.entities.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteDtoMapper {

    public Cliente toDomain(ClienteRequest request){
        Cliente cliente = new Cliente();
        cliente.setNombre(request.nombre());
        cliente.setGenero(request.genero());
        cliente.setEdad(request.edad());
        cliente.setIdentificacion(request.identificacion());
        cliente.setDireccion(request.direccion());
        cliente.setTelefono(request.telefono());
        cliente.setClienteId(request.clienteId());
        cliente.setContrasena(request.contrasena());
        cliente.setEstado(request.estado());
        return cliente;
    }

    public ClienteResponse tResponse(Cliente cliente){
        return new ClienteResponse(
            cliente.getId(),
            cliente.getNombre(),
            cliente.getGenero(),
            cliente.getEdad(),
            cliente.getIdentificacion(),
            cliente.getDireccion(),
            cliente.getTelefono(),
            cliente.getClienteId(),
            cliente.isEstado()
        );
    }
}
