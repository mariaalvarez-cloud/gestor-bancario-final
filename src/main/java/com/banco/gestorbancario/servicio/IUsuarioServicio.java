package com.banco.gestorbancario.servicio;

import com.banco.gestorbancario.entidad.Usuario;
import java.util.List;

public interface IUsuarioServicio {

    Usuario crearUsuario(Usuario usuario);

    Usuario actualizarUsuario(Long id, Usuario usuario);

    void eliminarUsuario(Long id);

    Usuario obtenerUsuarioPorId(Long id);

    List<Usuario> listarUsuarios();

}
