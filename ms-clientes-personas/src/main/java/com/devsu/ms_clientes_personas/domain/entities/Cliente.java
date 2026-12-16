package com.devsu.ms_clientes_personas.domain.entities;

public class Cliente extends Persona {

    private Long clienteId;
    private String contrasena;
    private boolean estado;

    // Declaracion de los constructores super()
    public Cliente() {
        super();
    }

    // Declaracion de los constructores

    public Cliente(Long id, String nombre, char genero, String identificacion, String direccion,
            String telefono, Integer edad, Long clienteId, String contrasena, Boolean estado) {

        super(id, nombre, genero, identificacion, direccion, telefono, edad);
        this.clienteId = clienteId;
        this.contrasena = contrasena;
        this.estado = estado;
    }

    // ----- Regla de Negocio -----

    // Regla que se encarga de activar y desactivar el usuario aplicando un Not
    public void activarDesactivar(Boolean estadoInput) {
        this.estado = !estadoInput;
    }

    // Regla validar la contraseña en momento de cambiar la contraseña
    public void cambiarContrasena(String nuevaContrasena) {
        if (nuevaContrasena.equals(null) || nuevaContrasena.isBlank())
            throw new IllegalArgumentException("La contraseña no puede estar vacia");
        this.contrasena = nuevaContrasena;
    }

    // Declaracion de Getter and Setter
    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

}
