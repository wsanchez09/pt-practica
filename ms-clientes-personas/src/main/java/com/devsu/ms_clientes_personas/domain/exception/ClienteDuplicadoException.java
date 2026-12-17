package com.devsu.ms_clientes_personas.domain.exception;

public class ClienteDuplicadoException extends RuntimeException {

    public ClienteDuplicadoException(String field, String valor){
        super("Ya existe un cliente con " + field + ": " + valor);
    }
}
