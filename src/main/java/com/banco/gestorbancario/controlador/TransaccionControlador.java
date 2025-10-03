package com.banco.gestorbancario.controlador;

import com.banco.gestorbancario.entidad.Transaccion;
import com.banco.gestorbancario.servicio.ITransaccionServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transacciones")
public class TransaccionControlador {

    private final ITransaccionServicio transaccionServicio;

    public TransaccionControlador(ITransaccionServicio transaccionServicio) {
        this.transaccionServicio = transaccionServicio;
    }

    @PostMapping("/deposito/{cuentaId}")
    public ResponseEntity<Transaccion> realizarDeposito(
            @PathVariable("cuentaId") Long cuentaId,
            @RequestParam("monto") Double monto) {
        return ResponseEntity.ok(transaccionServicio.realizarDeposito(cuentaId, monto));
    }

    @PostMapping("/retiro/{cuentaId}")
    public ResponseEntity<Transaccion> realizarRetiro(
            @PathVariable("cuentaId") Long cuentaId,
            @RequestParam("monto") Double monto) {
        return ResponseEntity.ok(transaccionServicio.realizarRetiro(cuentaId, monto));
    }

    @PostMapping("/transferencia")
    public ResponseEntity<Transaccion> realizarTransferencia(
            @RequestParam("cuentaOrigenId") Long cuentaOrigenId,
            @RequestParam("cuentaDestinoId") Long cuentaDestinoId,
            @RequestParam("monto") Double monto) {
        return ResponseEntity.ok(transaccionServicio.realizarTransferencia(cuentaOrigenId, cuentaDestinoId, monto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaccion> obtenerTransaccionPorId(@PathVariable("id") Long id) {
        return ResponseEntity.ok(transaccionServicio.obtenerTransaccionPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<Transaccion>> listarTransacciones() {
        return ResponseEntity.ok(transaccionServicio.listarTransacciones());
    }
}
