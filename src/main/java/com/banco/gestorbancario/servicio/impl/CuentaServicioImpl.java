package com.banco.gestorbancario.servicio.impl;

import com.banco.gestorbancario.entidad.CuentaBancaria;
import com.banco.gestorbancario.entidad.Usuario;
import com.banco.gestorbancario.excepcion.negocio.EntidadDuplicadaException;
import com.banco.gestorbancario.excepcion.negocio.RecursoNoEncontradoException;
import com.banco.gestorbancario.repositorio.CuentaRepositorio;
import com.banco.gestorbancario.repositorio.UsuarioRepositorio;
import com.banco.gestorbancario.servicio.ICuentaServicio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CuentaServicioImpl implements ICuentaServicio {

    private final CuentaRepositorio cuentaRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;

    public CuentaServicioImpl(CuentaRepositorio cuentaRepositorio, UsuarioRepositorio usuarioRepositorio) {
        this.cuentaRepositorio = cuentaRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @Override
    public CuentaBancaria crearCuenta(CuentaBancaria cuenta, Long usuarioId) {
        // Validar que el usuario exista
        Usuario usuario = usuarioRepositorio.findById(usuarioId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con id: " + usuarioId));

        // Validar que el número de cuenta sea único
        Optional<CuentaBancaria> existente = cuentaRepositorio.findByNumeroCuenta(cuenta.getNumeroCuenta());
        if (existente.isPresent()) {
            throw new EntidadDuplicadaException("Ya existe una cuenta con el número: " + cuenta.getNumeroCuenta());
        }

        cuenta.setUsuario(usuario);
        cuenta.setSaldo(cuenta.getSaldo() != null ? cuenta.getSaldo() : 0.0); // Si no viene saldo, inicia en 0
        return cuentaRepositorio.save(cuenta);
    }

    @Override
    public CuentaBancaria actualizarCuenta(Long id, CuentaBancaria cuenta) {
        CuentaBancaria existente = cuentaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cuenta no encontrada con id: " + id));

        // Validar si quieren cambiar número de cuenta
        if (!existente.getNumeroCuenta().equals(cuenta.getNumeroCuenta())) {
            cuentaRepositorio.findByNumeroCuenta(cuenta.getNumeroCuenta()).ifPresent(c -> {
                throw new EntidadDuplicadaException("El número de cuenta ya está en uso: " + cuenta.getNumeroCuenta());
            });
        }

        existente.setNumeroCuenta(cuenta.getNumeroCuenta());
        existente.setSaldo(cuenta.getSaldo());
        return cuentaRepositorio.save(existente);
    }

    @Override
    public void eliminarCuenta(Long id) {
        CuentaBancaria cuenta = cuentaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cuenta no encontrada con id: " + id));

        cuentaRepositorio.delete(cuenta);
    }

    @Override
    public CuentaBancaria obtenerCuentaPorId(Long id) {
        return cuentaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cuenta no encontrada con id: " + id));
    }

    @Override
    public List<CuentaBancaria> listarCuentas() {
        return cuentaRepositorio.findAll();
    }
}
