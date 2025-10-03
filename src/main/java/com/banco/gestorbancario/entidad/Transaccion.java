package com.banco.gestorbancario.entidad;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transacciones")
public class Transaccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoTransaccion tipo;

    @Column(nullable = false)
    private Double monto;

    @Column(nullable = false, updatable = false)
    private LocalDateTime fecha = LocalDateTime.now();

    // Cuenta origen (para retiros y transferencias)
    @ManyToOne
    @JoinColumn(name = "cuenta_origen_id", nullable = false)
    @JsonIgnoreProperties({"usuario", "cuentas"})
    private CuentaBancaria cuentaOrigen;

    // Cuenta destino (solo para transferencias)
    @ManyToOne
    @JoinColumn(name = "cuenta_destino_id")
    @JsonIgnoreProperties({"usuario", "cuentas"})
    private CuentaBancaria cuentaDestino;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public TipoTransaccion getTipo() { return tipo; }
    public void setTipo(TipoTransaccion tipo) { this.tipo = tipo; }

    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public CuentaBancaria getCuentaOrigen() { return cuentaOrigen; }
    public void setCuentaOrigen(CuentaBancaria cuentaOrigen) { this.cuentaOrigen = cuentaOrigen; }

    public CuentaBancaria getCuentaDestino() { return cuentaDestino; }
    public void setCuentaDestino(CuentaBancaria cuentaDestino) { this.cuentaDestino = cuentaDestino; }
}
