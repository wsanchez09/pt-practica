package com.devsu.ms_clientes_personas.application.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsu.ms_clientes_personas.application.dto.ClienteRequest;
import com.devsu.ms_clientes_personas.application.dto.ClienteResponse;
import com.devsu.ms_clientes_personas.application.mapper.ClienteDtoMapper;
import com.devsu.ms_clientes_personas.domain.entities.Cliente;
import com.devsu.ms_clientes_personas.domain.exception.ClienteDuplicadoException;
import com.devsu.ms_clientes_personas.domain.exception.ClienteNotFoundException;
import com.devsu.ms_clientes_personas.domain.port.out.ClienteRepositoryPort;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepositoryPort clienteRepositoryPort; // Este va a depender del PUERTO
    private final ClienteDtoMapper mapper;

    // Constructor
    public ClienteService(ClienteRepositoryPort clienteRepositoryPort, ClienteDtoMapper mapper) {
        this.clienteRepositoryPort = clienteRepositoryPort;
        this.mapper = mapper;
    }

    // Haremos un Transaccional de nuestros Cliente Response
    /**
     * Funcion encargada de crear un Cliente
     * 
     * @param request
     * @return ClienteResponse
     */
    @Transactional
    public ClienteResponse crear(ClienteRequest request) {

        // Procedemos a realizar las validaciones y levantar las Excepciones definida
        // por regla
        if (clienteRepositoryPort.existByIdentificacion(request.identificacion()))
            throw new ClienteDuplicadoException("Identificacion", request.identificacion());

        if (clienteRepositoryPort.existsByClienteId(request.clienteId()))
            throw new ClienteDuplicadoException("clienteId", request.clienteId().toString());

        Cliente cliente = mapper.toDomain(request);
        Cliente saved = clienteRepositoryPort.save(cliente);

        return mapper.tResponse(saved);

    }

    // Este transaccional es solo lectura
    /**
     * Funcion que devuelve a un cliente por su id
     * @param id
     * @return ClienteResponse
     */
    @Transactional(readOnly = true)
    public ClienteResponse obtenerPorId(Long id){
        Cliente cliente = clienteRepositoryPort.findById(id).orElseThrow(()-> new ClienteNotFoundException(id));
        return mapper.tResponse(cliente);
    }

    /**
     * Lista todos los clientes existentes
     * @return ClienteResponse
     */
    @Transactional(readOnly = true)
    public List<ClienteResponse> listar() {
        return clienteRepositoryPort.findAll().stream().map(mapper::tResponse).toList();
    }

    /**
     * Actualiza el registro de un cliente a traves de un Id
     * @param id
     * @param request
     * @return ClienteResponse
     */
    @Transactional
    public ClienteResponse actualizar(Long id, ClienteRequest request){
        Cliente existente = clienteRepositoryPort.findById(id).orElseThrow(()-> new ClienteNotFoundException(id));

        existente.setNombre(request.nombre());
        existente.setGenero(request.genero());
        existente.setEdad(request.edad());
        existente.setIdentificacion(request.identificacion());
        existente.setDireccion(request.direccion());
        existente.setTelefono(request.telefono());
        existente.setClienteId(request.clienteId());
        existente.setContrasena(request.contrasena());
        existente.setEstado(request.estado());

        Cliente actualizado = clienteRepositoryPort.save(existente);
        return mapper.tResponse(actualizado);
    }

    @Transactional
    public void eliminar(Long id){
        Cliente existente = clienteRepositoryPort.findById(id).orElseThrow(()-> new ClienteNotFoundException(id));
        clienteRepositoryPort.deleteById(existente.getId());
    }

    
}
