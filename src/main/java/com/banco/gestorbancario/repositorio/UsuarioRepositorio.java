package com.banco.gestorbancario.repositorio;

import com.banco.gestorbancario.entidad.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {
}
