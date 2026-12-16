package com.devsu.ms_clientes_personas.domain.entities;



public class Persona {
    
    private Long id;
    private String nombre;
    private char genero;
    private Integer edad;
    private String identificacion;
    private String direccion;
    private String telefono;

    //Declaracion de los Constructor
    public Persona() {
    }

    public Persona(long id, String nombre, char genero, String identificacion, String direccion, String telefono, Integer edad) {
        this.id = id;
        this.nombre = nombre;
        this.genero = genero;
        this.identificacion = identificacion;
        this.direccion = direccion;
        this.telefono = telefono;
        this.edad = edad;
    }

    //Metodo Getters y Setters

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public char getGenero() {
        return genero;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    
        
}
