package com.banco.gestorbancario.servicio.impl;

import com.banco.gestorbancario.entidad.CuentaBancaria;
import com.banco.gestorbancario.entidad.Transaccion;
import com.banco.gestorbancario.entidad.TipoTransaccion;
import com.banco.gestorbancario.excepcion.negocio.RecursoNoEncontradoException;
import com.banco.gestorbancario.excepcion.negocio.TransaccionNoValidaException;
import com.banco.gestorbancario.repositorio.CuentaRepositorio;
import com.banco.gestorbancario.repositorio.TransaccionRepositorio;
import com.banco.gestorbancario.servicio.ITransaccionServicio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransaccionServicioImpl implements ITransaccionServicio {

    private final TransaccionRepositorio transaccionRepositorio;
    private final CuentaRepositorio cuentaRepositorio;

    public TransaccionServicioImpl(TransaccionRepositorio transaccionRepositorio,
                                   CuentaRepositorio cuentaRepositorio) {
        this.transaccionRepositorio = transaccionRepositorio;
        this.cuentaRepositorio = cuentaRepositorio;
    }

    @Override
    public Transaccion realizarDeposito(Long cuentaId, Double monto) {
        CuentaBancaria cuenta = cuentaRepositorio.findById(cuentaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cuenta no encontrada con id: " + cuentaId));

        if (monto == null || monto <= 0) {
            throw new TransaccionNoValidaException("El monto del depósito debe ser mayor a 0.");
        }

        cuenta.setSaldo(cuenta.getSaldo() + monto);
        cuentaRepositorio.save(cuenta);

        Transaccion transaccion = new Transaccion();
        transaccion.setTipo(TipoTransaccion.DEPOSITO);
        transaccion.setMonto(monto);
        transaccion.setCuentaOrigen(cuenta);

        return transaccionRepositorio.save(transaccion);
    }

    @Override
    public Transaccion realizarRetiro(Long cuentaId, Double monto) {
        CuentaBancaria cuenta = cuentaRepositorio.findById(cuentaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cuenta no encontrada con id: " + cuentaId));

        if (monto == null || monto <= 0) {
            throw new TransaccionNoValidaException("El monto del retiro debe ser mayor a 0.");
        }

        if (cuenta.getSaldo() < monto) {
            throw new TransaccionNoValidaException("Saldo insuficiente para realizar el retiro.");
        }

        cuenta.setSaldo(cuenta.getSaldo() - monto);
        cuentaRepositorio.save(cuenta);

        Transaccion transaccion = new Transaccion();
        transaccion.setTipo(TipoTransaccion.RETIRO);
        transaccion.setMonto(monto);
        transaccion.setCuentaOrigen(cuenta);

        return transaccionRepositorio.save(transaccion);
    }

    @Override
    public Transaccion realizarTransferencia(Long cuentaOrigenId, Long cuentaDestinoId, Double monto) {
        if (cuentaOrigenId.equals(cuentaDestinoId)) {
            throw new TransaccionNoValidaException("No se puede transferir a la misma cuenta.");
        }

        CuentaBancaria cuentaOrigen = cuentaRepositorio.findById(cuentaOrigenId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cuenta origen no encontrada con id: " + cuentaOrigenId));

        CuentaBancaria cuentaDestino = cuentaRepositorio.findById(cuentaDestinoId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cuenta destino no encontrada con id: " + cuentaDestinoId));

        if (monto == null || monto <= 0) {
            throw new TransaccionNoValidaException("El monto de la transferencia debe ser mayor a 0.");
        }

        if (cuentaOrigen.getSaldo() < monto) {
            throw new TransaccionNoValidaException("Saldo insuficiente en la cuenta origen.");
        }

        // Actualizar saldos
        cuentaOrigen.setSaldo(cuentaOrigen.getSaldo() - monto);
        cuentaDestino.setSaldo(cuentaDestino.getSaldo() + monto);

        cuentaRepositorio.save(cuentaOrigen);
        cuentaRepositorio.save(cuentaDestino);

        Transaccion transaccion = new Transaccion();
        transaccion.setTipo(TipoTransaccion.TRANSFERENCIA);
        transaccion.setMonto(monto);
        transaccion.setCuentaOrigen(cuentaOrigen);
        transaccion.setCuentaDestino(cuentaDestino);

        return transaccionRepositorio.save(transaccion);
    }

    @Override
    public Transaccion obtenerTransaccionPorId(Long id) {
        return transaccionRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Transacción no encontrada con id: " + id));
    }

    @Override
    public List<Transaccion> listarTransacciones() {
        return transaccionRepositorio.findAll();
    }
}
