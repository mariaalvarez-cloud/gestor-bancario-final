package com.banco.gestorbancario.servicio.impl;

import com.banco.gestorbancario.entidad.Usuario;
import com.banco.gestorbancario.excepcion.negocio.EntidadDuplicadaException;
import com.banco.gestorbancario.excepcion.negocio.RecursoNoEncontradoException;
import com.banco.gestorbancario.repositorio.UsuarioRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UsuarioServicioImplTest {

    @Mock
    private UsuarioRepositorio usuarioRepositorio;

    @InjectMocks
    private UsuarioServicioImpl usuarioServicio;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Juan");
        usuario.setCorreo("juan@test.com");
        usuario.setTelefono("12345");
    }

    @Test
    void crearUsuario_exitoso() {
        when(usuarioRepositorio.findByCorreo(usuario.getCorreo())).thenReturn(Optional.empty());
        when(usuarioRepositorio.save(usuario)).thenReturn(usuario);

        Usuario creado = usuarioServicio.crearUsuario(usuario);

        assertNotNull(creado);
        assertEquals("Juan", creado.getNombre());
        verify(usuarioRepositorio, times(1)).save(usuario);
    }

    @Test
    void crearUsuario_correoDuplicado() {
        when(usuarioRepositorio.findByCorreo(usuario.getCorreo())).thenReturn(Optional.of(usuario));
        assertThrows(EntidadDuplicadaException.class, () -> usuarioServicio.crearUsuario(usuario));
    }

    @Test
    void actualizarUsuario_noExiste() {
        when(usuarioRepositorio.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RecursoNoEncontradoException.class, () -> usuarioServicio.actualizarUsuario(1L, usuario));
    }

    @Test
    void listarUsuarios() {
        when(usuarioRepositorio.findAll()).thenReturn(Arrays.asList(usuario));
        List<Usuario> usuarios = usuarioServicio.listarUsuarios();
        assertEquals(1, usuarios.size());
    }
}
