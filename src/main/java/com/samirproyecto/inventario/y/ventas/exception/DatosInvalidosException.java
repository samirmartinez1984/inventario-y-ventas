package com.samirproyecto.inventario.y.ventas.exception;

public class DatosInvalidosException extends RuntimeException{
    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}
