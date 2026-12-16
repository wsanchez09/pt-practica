package com.devsu.ms_clientes_personas.infrastructure.persistence.adapter;

import org.springframework.stereotype.Component;

import com.devsu.ms_clientes_personas.domain.entities.Cliente;
import com.devsu.ms_clientes_personas.domain.port.out.ClienteRepositoryPort;
import com.devsu.ms_clientes_personas.infrastructure.persistence.entity.ClienteEntity;
import com.devsu.ms_clientes_personas.infrastructure.persistence.mapper.ClientePersistenceMapper;
import com.devsu.ms_clientes_personas.infrastructure.persistence.repository.ClienteJpaRepository;

import java.util.List;
import java.util.Optional;

@Component
public class ClienteRepositoryAdapter implements ClienteRepositoryPort{

    private final ClienteJpaRepository jpaRepository;
    private final ClientePersistenceMapper mapper;

    //Constructor
    public ClienteRepositoryAdapter(ClienteJpaRepository jpaRepository, ClientePersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    //Declaracion de los diferentes Métodos
    @Override
    public Cliente save(Cliente cliente){
        ClienteEntity entity = mapper.toEntity(cliente);
        ClienteEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(entity);
    }

    @Override
    public Optional<Cliente> findById(Long id){
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Cliente> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existByIdentificacion(String identificacion){
        return jpaRepository.existsByIdentificacion(identificacion);
    }

    @Override
    public boolean existsByClienteId(String clienteId){
        return jpaRepository.existsByClienteId(clienteId);
    }
}
