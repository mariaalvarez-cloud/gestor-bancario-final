package com.banco.gestorbancario.servicio.impl;

import com.banco.gestorbancario.entidad.CuentaBancaria;
import com.banco.gestorbancario.entidad.Usuario;
import com.banco.gestorbancario.excepcion.negocio.EntidadDuplicadaException;
import com.banco.gestorbancario.excepcion.negocio.RecursoNoEncontradoException;
import com.banco.gestorbancario.repositorio.CuentaRepositorio;
import com.banco.gestorbancario.repositorio.UsuarioRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CuentaServicioImplTest {

    @Mock
    private CuentaRepositorio cuentaRepositorio;

    @Mock
    private UsuarioRepositorio usuarioRepositorio;

    @InjectMocks
    private CuentaServicioImpl cuentaServicio;

    private Usuario usuario;
    private CuentaBancaria cuenta;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setCorreo("test@test.com");

        cuenta = new CuentaBancaria();
        cuenta.setId(1L);
        cuenta.setNumeroCuenta("12345");
        cuenta.setSaldo(1000.0);
    }

    @Test
    void crearCuenta_exitoso() {
        when(usuarioRepositorio.findById(1L)).thenReturn(Optional.of(usuario));
        when(cuentaRepositorio.findByNumeroCuenta(cuenta.getNumeroCuenta())).thenReturn(Optional.empty());
        when(cuentaRepositorio.save(cuenta)).thenReturn(cuenta);

        CuentaBancaria creada = cuentaServicio.crearCuenta(cuenta, 1L);

        assertNotNull(creada);
        assertEquals("12345", creada.getNumeroCuenta());
    }

    @Test
    void crearCuenta_usuarioNoExiste() {
        when(usuarioRepositorio.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RecursoNoEncontradoException.class, () -> cuentaServicio.crearCuenta(cuenta, 1L));
    }

    @Test
    void crearCuenta_numeroDuplicado() {
        when(usuarioRepositorio.findById(1L)).thenReturn(Optional.of(usuario));
        when(cuentaRepositorio.findByNumeroCuenta(cuenta.getNumeroCuenta())).thenReturn(Optional.of(cuenta));
        assertThrows(EntidadDuplicadaException.class, () -> cuentaServicio.crearCuenta(cuenta, 1L));
    }

    @Test
    void obtenerCuentaPorId_noExiste() {
        when(cuentaRepositorio.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RecursoNoEncontradoException.class, () -> cuentaServicio.obtenerCuentaPorId(1L));
    }
}
