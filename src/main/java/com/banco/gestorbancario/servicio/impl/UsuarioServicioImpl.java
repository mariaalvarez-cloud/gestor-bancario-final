package com.banco.gestorbancario.servicio.impl;

import com.banco.gestorbancario.entidad.Usuario;
import com.banco.gestorbancario.excepcion.negocio.EntidadDuplicadaException;
import com.banco.gestorbancario.excepcion.negocio.RecursoNoEncontradoException;
import com.banco.gestorbancario.repositorio.UsuarioRepositorio;
import com.banco.gestorbancario.servicio.IUsuarioServicio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServicioImpl implements IUsuarioServicio {

    private final UsuarioRepositorio usuarioRepositorio;

    public UsuarioServicioImpl(UsuarioRepositorio usuarioRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @Override
    public Usuario crearUsuario(Usuario usuario) {
        // Verificar si ya existe un usuario con el mismo correo
        Optional<Usuario> existente = usuarioRepositorio.findByCorreo(usuario.getCorreo());
        if (existente.isPresent()) {
            throw new EntidadDuplicadaException("Ya existe un usuario con el correo: " + usuario.getCorreo());
        }
        return usuarioRepositorio.save(usuario);
    }

    @Override
    public Usuario actualizarUsuario(Long id, Usuario usuario) {
        Usuario existente = usuarioRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con id: " + id));

        // Validar correo duplicado si lo cambian
        if (!existente.getCorreo().equals(usuario.getCorreo())) {
            usuarioRepositorio.findByCorreo(usuario.getCorreo()).ifPresent(u -> {
                throw new EntidadDuplicadaException("El correo ya está en uso: " + usuario.getCorreo());
            });
        }

        existente.setNombre(usuario.getNombre());
        existente.setCorreo(usuario.getCorreo());
        existente.setTelefono(usuario.getTelefono());

        return usuarioRepositorio.save(existente);
    }

    @Override
    public void eliminarUsuario(Long id) {
        Usuario usuario = usuarioRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con id: " + id));

        usuarioRepositorio.delete(usuario);
    }

    @Override
    public Usuario obtenerUsuarioPorId(Long id) {
        return usuarioRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con id: " + id));
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return usuarioRepositorio.findAll();
    }
}
