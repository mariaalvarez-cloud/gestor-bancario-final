package com.banco.gestorbancario.servicio.impl;

import com.banco.gestorbancario.entidad.CuentaBancaria;
import com.banco.gestorbancario.entidad.Usuario;
import com.banco.gestorbancario.excepcion.negocio.RecursoNoEncontradoException;
import com.banco.gestorbancario.excepcion.negocio.TransaccionNoValidaException;
import com.banco.gestorbancario.repositorio.CuentaRepositorio;
import com.banco.gestorbancario.repositorio.TransaccionRepositorio;
import com.banco.gestorbancario.repositorio.UsuarioRepositorio;
import com.banco.gestorbancario.servicio.ICuentaServicio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CuentaServicioImpl implements ICuentaServicio {

    private final CuentaRepositorio cuentaRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;
    private final TransaccionRepositorio transaccionRepositorio;

    public CuentaServicioImpl(CuentaRepositorio cuentaRepositorio,
                              UsuarioRepositorio usuarioRepositorio,
                              TransaccionRepositorio transaccionRepositorio) {
        this.cuentaRepositorio = cuentaRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
        this.transaccionRepositorio = transaccionRepositorio;
    }

    @Override
    public CuentaBancaria crearCuenta(CuentaBancaria cuenta, Long usuarioId) {
        Usuario usuario = usuarioRepositorio.findById(usuarioId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado id: " + usuarioId));
        cuenta.setUsuario(usuario);
        // saldo inicial si viene nulo
        if (cuenta.getSaldo() == null) {
            cuenta.setSaldo(0.0);
        }
        return cuentaRepositorio.save(cuenta);
    }

    @Override
    public CuentaBancaria actualizarCuenta(Long id, CuentaBancaria cuenta) {
        // NOTA: por buenas prácticas bancarias, no se debe permitir editar saldo directo.
        // Este método se mantiene por compatibilidad (p. ej. con tests o para editar metadatos no críticos)
        // Aquí solo actualiza campos NO financieros. Si no quieres permitir NADA, puedes lanzar excepción.
        CuentaBancaria existente = cuentaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cuenta no encontrada id: " + id));

        // Ejemplo: permitir cambiar el numeroCuenta si el negocio lo aprueba.
        // Si NO quieres permitir ni eso, comenta esta línea o lanza TransaccionNoValidaException.
        if (cuenta.getNumeroCuenta() != null && !cuenta.getNumeroCuenta().isBlank()) {
            existente.setNumeroCuenta(cuenta.getNumeroCuenta());
        }

        // Nunca tocar saldo aquí (solo via transacciones)
        // existente.setSaldo(...);  // ❌ PROHIBIDO

        // El usuario asociado tampoco debería cambiarse por aquí
        return cuentaRepositorio.save(existente);
    }

    @Override
    public void eliminarCuenta(Long id) {
        CuentaBancaria cuenta = cuentaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cuenta no encontrada id: " + id));

        long movimientos = transaccionRepositorio.countByCuentaOrigenIdOrCuentaDestinoId(id, id);
        if (movimientos > 0) {
            throw new TransaccionNoValidaException(
                    "La cuenta tiene transacciones asociadas y no puede eliminarse.");
        }

        cuentaRepositorio.delete(cuenta);
    }

    @Override
    @Transactional(readOnly = true)
    public CuentaBancaria obtenerCuentaPorId(Long id) {
        return cuentaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cuenta no encontrada id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CuentaBancaria> listarCuentas() {
        return cuentaRepositorio.findAll();
    }
}
