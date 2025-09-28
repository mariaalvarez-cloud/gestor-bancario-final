package com.banco.gestorbancario.servicio;

import com.banco.gestorbancario.entidad.CuentaBancaria;
import com.banco.gestorbancario.entidad.Usuario;
import com.banco.gestorbancario.repositorio.CuentaRepositorio;
import com.banco.gestorbancario.repositorio.UsuarioRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CuentaServicioTest {

    private CuentaRepositorio cuentaRepositorio;
    private UsuarioRepositorio usuarioRepositorio;
    private CuentaServicio cuentaServicio;

    @BeforeEach
    void setUp() {
        cuentaRepositorio = Mockito.mock(CuentaRepositorio.class);
        usuarioRepositorio = Mockito.mock(UsuarioRepositorio.class);
        cuentaServicio = new CuentaServicio(cuentaRepositorio, usuarioRepositorio);
    }

    @Test
    void depositar_exito() {
        CuentaBancaria cuenta = new CuentaBancaria();
        cuenta.setId(1L);
        cuenta.setSaldo(100.0);

        when(cuentaRepositorio.findById(1L)).thenReturn(Optional.of(cuenta));
        when(cuentaRepositorio.save(any())).thenReturn(cuenta);

        CuentaBancaria resultado = cuentaServicio.depositar(1L, 50.0);
        assertEquals(150.0, resultado.getSaldo());
    }

    @Test
    void retirar_falla_saldoInsuficiente() {
        CuentaBancaria cuenta = new CuentaBancaria();
        cuenta.setId(1L);
        cuenta.setSaldo(50.0);

        when(cuentaRepositorio.findById(1L)).thenReturn(Optional.of(cuenta));

        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                cuentaServicio.retirar(1L, 100.0));

        assertEquals("Saldo insuficiente", exception.getMessage());
    }
}
