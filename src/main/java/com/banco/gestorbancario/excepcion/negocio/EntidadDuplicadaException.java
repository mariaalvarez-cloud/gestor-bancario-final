package com.banco.gestorbancario.excepcion.negocio;

public class EntidadDuplicadaException extends RuntimeException {
    public EntidadDuplicadaException(String mensaje) {
        super(mensaje);
    }
}
