package com.banco.gestorbancario.servicio.impl;

import com.banco.gestorbancario.entidad.CuentaBancaria;
import com.banco.gestorbancario.entidad.Transaccion;
import com.banco.gestorbancario.excepcion.negocio.RecursoNoEncontradoException;
import com.banco.gestorbancario.excepcion.negocio.TransaccionNoValidaException;
import com.banco.gestorbancario.repositorio.CuentaRepositorio;
import com.banco.gestorbancario.repositorio.TransaccionRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TransaccionServicioImplTest {

    @Mock
    private TransaccionRepositorio transaccionRepositorio;

    @Mock
    private CuentaRepositorio cuentaRepositorio;

    @InjectMocks
    private TransaccionServicioImpl transaccionServicio;

    private CuentaBancaria cuenta;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cuenta = new CuentaBancaria();
        cuenta.setId(1L);
        cuenta.setNumeroCuenta("12345");
        cuenta.setSaldo(1000.0);
    }

    @Test
    void realizarDeposito_exitoso() {
        when(cuentaRepositorio.findById(1L)).thenReturn(Optional.of(cuenta));
        when(transaccionRepositorio.save(any(Transaccion.class))).thenAnswer(i -> i.getArguments()[0]);

        Transaccion t = transaccionServicio.realizarDeposito(1L, 500.0);

        assertNotNull(t);
        assertEquals(1500.0, cuenta.getSaldo());
    }

    @Test
    void realizarDeposito_montoInvalido() {
        when(cuentaRepositorio.findById(1L)).thenReturn(Optional.of(cuenta));
        assertThrows(TransaccionNoValidaException.class, () -> transaccionServicio.realizarDeposito(1L, -100.0));
    }

    @Test
    void realizarRetiro_saldoInsuficiente() {
        when(cuentaRepositorio.findById(1L)).thenReturn(Optional.of(cuenta));
        assertThrows(TransaccionNoValidaException.class, () -> transaccionServicio.realizarRetiro(1L, 2000.0));
    }

    @Test
    void realizarTransferencia_exitoso() {
        CuentaBancaria destino = new CuentaBancaria();
        destino.setId(2L);
        destino.setNumeroCuenta("54321");
        destino.setSaldo(500.0);

        when(cuentaRepositorio.findById(1L)).thenReturn(Optional.of(cuenta));
        when(cuentaRepositorio.findById(2L)).thenReturn(Optional.of(destino));
        when(transaccionRepositorio.save(any(Transaccion.class))).thenAnswer(i -> i.getArguments()[0]);

        Transaccion t = transaccionServicio.realizarTransferencia(1L, 2L, 200.0);

        assertNotNull(t);
        assertEquals(800.0, cuenta.getSaldo());
        assertEquals(700.0, destino.getSaldo());
    }
}
