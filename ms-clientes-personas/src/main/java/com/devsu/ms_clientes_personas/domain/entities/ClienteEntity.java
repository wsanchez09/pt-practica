package com.devsu.ms_clientes_personas.domain.entities;

public class ClienteEntity {
    
    private long clienteId;
    private String contrasena;
    private boolean estado;
    private PersonaEntity persona;

    //Metodos Getters and Setters
    public long getClienteId() {
        return clienteId;
    }
    public void setClienteId(long clienteId) {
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
    public PersonaEntity getPersona() {
        return persona;
    }
    public void setPersona(PersonaEntity persona) {
        this.persona = persona;
    }
    

}
