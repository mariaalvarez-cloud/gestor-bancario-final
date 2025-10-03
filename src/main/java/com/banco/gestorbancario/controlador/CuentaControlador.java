package com.banco.gestorbancario.controlador;

import com.banco.gestorbancario.entidad.CuentaBancaria;
import com.banco.gestorbancario.servicio.ICuentaServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuentas")
public class CuentaControlador {

    private final ICuentaServicio cuentaServicio;

    public CuentaControlador(ICuentaServicio cuentaServicio) {
        this.cuentaServicio = cuentaServicio;
    }

    // Crear cuenta asociada a un usuario existente
    @PostMapping("/usuario/{usuarioId}")
    public ResponseEntity<CuentaBancaria> crearCuenta(
            @RequestBody CuentaBancaria cuenta,
            @PathVariable("usuarioId") Long usuarioId) {
        return ResponseEntity.ok(cuentaServicio.crearCuenta(cuenta, usuarioId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CuentaBancaria> actualizarCuenta(
            @PathVariable("id") Long id,
            @RequestBody CuentaBancaria cuenta) {
        return ResponseEntity.ok(cuentaServicio.actualizarCuenta(id, cuenta));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCuenta(@PathVariable("id") Long id) {
        cuentaServicio.eliminarCuenta(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CuentaBancaria> obtenerCuentaPorId(@PathVariable("id") Long id) {
        return ResponseEntity.ok(cuentaServicio.obtenerCuentaPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<CuentaBancaria>> listarCuentas() {
        return ResponseEntity.ok(cuentaServicio.listarCuentas());
    }
}
