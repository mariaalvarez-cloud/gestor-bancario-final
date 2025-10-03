package com.banco.gestorbancario.excepcion.negocio;

public class TransaccionNoValidaException extends RuntimeException {
    public TransaccionNoValidaException(String mensaje) {
        super(mensaje);
    }
}
