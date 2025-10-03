package com.banco.gestorbancario.repositorio;

import com.banco.gestorbancario.entidad.Transaccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransaccionRepositorio extends JpaRepository<Transaccion, Long> {
}
