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

    // ✅ Depósito
    @PostMapping("/deposito/{cuentaId}")
    public ResponseEntity<Transaccion> realizarDeposito(@PathVariable Long cuentaId, @RequestParam Double monto) {
        return ResponseEntity.ok(transaccionServicio.realizarDeposito(cuentaId, monto));
    }

    // ✅ Retiro
    @PostMapping("/retiro/{cuentaId}")
    public ResponseEntity<Transaccion> realizarRetiro(@PathVariable Long cuentaId, @RequestParam Double monto) {
        return ResponseEntity.ok(transaccionServicio.realizarRetiro(cuentaId, monto));
    }

    // ✅ Transferencia
    @PostMapping("/transferencia")
    public ResponseEntity<Transaccion> realizarTransferencia(
            @RequestParam Long cuentaOrigenId,
            @RequestParam Long cuentaDestinoId,
            @RequestParam Double monto) {
        return ResponseEntity.ok(transaccionServicio.realizarTransferencia(cuentaOrigenId, cuentaDestinoId, monto));
    }

    // ✅ Consultar transacción
    @GetMapping("/{id}")
    public ResponseEntity<Transaccion> obtenerTransaccionPorId(@PathVariable Long id) {
        return ResponseEntity.ok(transaccionServicio.obtenerTransaccionPorId(id));
    }

    // ✅ Listar todas
    @GetMapping
    public ResponseEntity<List<Transaccion>> listarTransacciones() {
        return ResponseEntity.ok(transaccionServicio.listarTransacciones());
    }
}
