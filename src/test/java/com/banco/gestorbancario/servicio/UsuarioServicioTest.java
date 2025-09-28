package com.banco.gestorbancario.servicio;

import com.banco.gestorbancario.entidad.Usuario;
import com.banco.gestorbancario.repositorio.UsuarioRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UsuarioServicioTest {

    private UsuarioRepositorio usuarioRepositorio;
    private UsuarioServicio usuarioServicio;

    @BeforeEach
    void setUp() {
        usuarioRepositorio = Mockito.mock(UsuarioRepositorio.class);
        usuarioServicio = new UsuarioServicio(usuarioRepositorio);
    }

    @Test
    void crearUsuario_exito() {
        Usuario usuario = new Usuario();
        usuario.setNombre("Pedro");
        usuario.setCorreo("pedro@gmail.com");
        usuario.setTelefono("123456");

        when(usuarioRepositorio.save(any())).thenReturn(usuario);

        Usuario resultado = usuarioServicio.crear(usuario);
        assertNotNull(resultado);
        assertEquals("Pedro", resultado.getNombre());
    }

    @Test
    void obtenerPorId_falla() {
        when(usuarioRepositorio.findById(99L)).thenReturn(Optional.empty());

        Optional<Usuario> resultado = usuarioServicio.obtenerPorId(99L);
        assertTrue(resultado.isEmpty());
    }
}
