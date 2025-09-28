package com.banco.gestorbancario.servicio;

import com.banco.gestorbancario.entidad.CuentaBancaria;
import com.banco.gestorbancario.entidad.Usuario;
import com.banco.gestorbancario.repositorio.CuentaRepositorio;
import com.banco.gestorbancario.repositorio.UsuarioRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CuentaServicio {

    private final CuentaRepositorio cuentaRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;

    public CuentaServicio(CuentaRepositorio cuentaRepositorio, UsuarioRepositorio usuarioRepositorio) {
        this.cuentaRepositorio = cuentaRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
    }

    public List<CuentaBancaria> obtenerCuentasPorUsuario(Long usuarioId) {
        return cuentaRepositorio.findByUsuarioId(usuarioId);
    }

    public Optional<CuentaBancaria> obtenerPorId(Long id) {
        return cuentaRepositorio.findById(id);
    }

    public CuentaBancaria crearCuenta(Long usuarioId, CuentaBancaria cuenta) {
        Usuario usuario = usuarioRepositorio.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        cuenta.setUsuario(usuario);
        cuenta.setSaldo(0.0);
        return cuentaRepositorio.save(cuenta);
    }

    public CuentaBancaria depositar(Long cuentaId, double monto) {
        CuentaBancaria cuenta = cuentaRepositorio.findById(cuentaId)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        cuenta.setSaldo(cuenta.getSaldo() + monto);
        return cuentaRepositorio.save(cuenta);
    }

    public CuentaBancaria retirar(Long cuentaId, double monto) {
        CuentaBancaria cuenta = cuentaRepositorio.findById(cuentaId)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        if (cuenta.getSaldo() < monto) {
            throw new RuntimeException("Saldo insuficiente");
        }

        cuenta.setSaldo(cuenta.getSaldo() - monto);
        return cuentaRepositorio.save(cuenta);
    }
}
