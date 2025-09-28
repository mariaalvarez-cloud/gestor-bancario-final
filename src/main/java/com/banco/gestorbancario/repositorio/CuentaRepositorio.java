package com.banco.gestorbancario.repositorio;

import com.banco.gestorbancario.entidad.CuentaBancaria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CuentaRepositorio extends JpaRepository<CuentaBancaria, Long> {
    List<CuentaBancaria> findByUsuarioId(Long usuarioId);
}
