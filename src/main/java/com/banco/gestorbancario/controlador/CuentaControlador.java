package com.banco.gestorbancario.controlador;

import com.banco.gestorbancario.entidad.CuentaBancaria;
import com.banco.gestorbancario.servicio.CuentaServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuentas")
public class CuentaControlador {

    private final CuentaServicio cuentaServicio;

    public CuentaControlador(CuentaServicio cuentaServicio) {
        this.cuentaServicio = cuentaServicio;
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<CuentaBancaria> obtenerCuentasPorUsuario(@PathVariable Long usuarioId) {
        return cuentaServicio.obtenerCuentasPorUsuario(usuarioId);
    }

    @PostMapping("/usuario/{usuarioId}")
    public CuentaBancaria crearCuenta(@PathVariable Long usuarioId, @RequestBody CuentaBancaria cuenta) {
        return cuentaServicio.crearCuenta(usuarioId, cuenta);
    }

    @PostMapping("/{cuentaId}/depositar")
    public ResponseEntity<CuentaBancaria> depositar(@PathVariable Long cuentaId, @RequestParam double monto) {
        return ResponseEntity.ok(cuentaServicio.depositar(cuentaId, monto));
    }

    @PostMapping("/{cuentaId}/retirar")
    public ResponseEntity<?> retirar(@PathVariable Long cuentaId, @RequestParam double monto) {
        try {
            CuentaBancaria cuenta = cuentaServicio.retirar(cuentaId, monto);
            return ResponseEntity.ok(cuenta);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
