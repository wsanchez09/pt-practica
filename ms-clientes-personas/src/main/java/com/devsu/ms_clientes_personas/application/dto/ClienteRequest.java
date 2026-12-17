package com.devsu.ms_clientes_personas.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClienteRequest(@NotBlank String nombre, char genero, Integer edad, @NotBlank String identificacion,
        String direccion, String telefono, @NotNull Long clienteId, @NotBlank String contrasena,
        @NotNull Boolean estado) {
}
