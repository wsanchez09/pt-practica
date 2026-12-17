package com.devsu.ms_clientes_personas.application.dto;

import jakarta.validation.constraints.NotBlank;

public record ClienteRequest(@NotBlank String nombre, char genero, Integer edad, @NotBlank String identificacion,
        String direccion, String telefono, @NotBlank Long clienteId, @NotBlank String contrasena,
        @NotBlank Boolean estado) {
}
