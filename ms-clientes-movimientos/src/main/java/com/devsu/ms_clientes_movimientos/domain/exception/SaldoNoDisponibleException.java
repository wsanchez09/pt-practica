package com.devsu.ms_clientes_movimientos.domain.exception;

public class SaldoNoDisponibleException extends RuntimeException{

    public SaldoNoDisponibleException() {
        super("Saldo no disponible");
    }
}
