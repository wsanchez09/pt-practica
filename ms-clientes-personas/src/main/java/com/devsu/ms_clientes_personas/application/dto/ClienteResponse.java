package com.devsu.ms_clientes_personas.application.dto;

public record ClienteResponse(Long id, String nombre, char genero, Integer edad, String identificacion,
        String direccion, String telefono, Long clienteId, Boolean estado) {
}
