package com.banco.gestorbancario.repositorio;

import com.banco.gestorbancario.entidad.Transaccion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransaccionRepositorio extends JpaRepository<Transaccion, Long> {

    // Cuenta cuántas transacciones referencian a la cuenta como origen o destino
    long countByCuentaOrigenIdOrCuentaDestinoId(Long cuentaOrigenId, Long cuentaDestinoId);
}
