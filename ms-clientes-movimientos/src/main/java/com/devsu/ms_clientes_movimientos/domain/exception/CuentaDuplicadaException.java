package com.devsu.ms_clientes_movimientos.domain.exception;

public class CuentaDuplicadaException extends RuntimeException {

    public CuentaDuplicadaException(String numeroCuenta){
        super("Ya existe una cuenta con el numero: "+ numeroCuenta);
    }
}
