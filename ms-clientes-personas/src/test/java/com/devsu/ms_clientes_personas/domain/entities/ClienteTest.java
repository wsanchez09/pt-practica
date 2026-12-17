package com.devsu.ms_clientes_personas.domain.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ClienteTest {

    @Test
    void constructorDebeRetenerDatosDePersonaYCliente() {
        Cliente cliente = new Cliente(
                1L,
                "Jose Lema",
                'M',
                "0102030405",
                "Otavalo sn y principal",
                "098254785",
                30,
                100L,
                "1234",
                true);

        assertEquals(1L, cliente.getId());
        assertEquals("Jose Lema", cliente.getNombre());
        assertEquals('M', cliente.getGenero());
        assertEquals("0102030405", cliente.getIdentificacion());
        assertEquals("Otavalo sn y principal", cliente.getDireccion());
        assertEquals("098254785", cliente.getTelefono());
        assertEquals(30, cliente.getEdad());
        assertEquals(100L, cliente.getClienteId());
        assertEquals("1234", cliente.getContrasena());
        assertTrue(cliente.isEstado());
    }

    @Test
    void activarDesactivarDebeInvertirEstadoRecibido() {
        Cliente cliente = new Cliente();
        cliente.setEstado(false);

        cliente.activarDesactivar(true);

        assertFalse(cliente.isEstado());
    }

    @Test
    void cambiarContrasenaConValorValidoDebeActualizar() {
        Cliente cliente = new Cliente();
        cliente.setContrasena("1234");

        cliente.cambiarContrasena("nuevaClave");

        assertEquals("nuevaClave", cliente.getContrasena());
    }

    @Test
    void cambiarContrasenaConBlancoDebeLanzarIllegalArgumentException() {
        Cliente cliente = new Cliente();
        cliente.setContrasena("1234");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> cliente.cambiarContrasena("   "));

        assertEquals("La contraseña no puede estar vacia", ex.getMessage());
        assertEquals("1234", cliente.getContrasena());
    }
}
