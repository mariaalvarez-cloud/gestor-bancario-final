package com.banco.gestorbancario.servicio;

import com.banco.gestorbancario.entidad.CuentaBancaria;
import java.util.List;

public interface ICuentaServicio {

    CuentaBancaria crearCuenta(CuentaBancaria cuenta, Long usuarioId);

    CuentaBancaria actualizarCuenta(Long id, CuentaBancaria cuenta);

    void eliminarCuenta(Long id);

    CuentaBancaria obtenerCuentaPorId(Long id);

    List<CuentaBancaria> listarCuentas();

}
