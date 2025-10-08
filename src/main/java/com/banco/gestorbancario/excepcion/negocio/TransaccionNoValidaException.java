package com.banco.gestorbancario.excepcion.negocio;

/**
 * Excepción personalizada para manejar operaciones financieras inválidas,
 * como intentos de eliminar una cuenta con transacciones asociadas,
 * realizar retiros sin saldo suficiente, o transferencias inválidas.
 */
public class TransaccionNoValidaException extends RuntimeException {

    public TransaccionNoValidaException(String mensaje) {
        super(mensaje);
    }

    public TransaccionNoValidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
