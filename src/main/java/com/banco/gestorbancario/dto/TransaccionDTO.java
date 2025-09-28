package com.banco.gestorbancario.dto;

public class TransaccionDTO {

    private Long cuentaId;
    private Double monto;

    public TransaccionDTO() {}

    public TransaccionDTO(Long cuentaId, Double monto) {
        this.cuentaId = cuentaId;
        this.monto = monto;
    }

    public Long getCuentaId() { return cuentaId; }
    public void setCuentaId(Long cuentaId) { this.cuentaId = cuentaId; }

    public Double getMonto() { return monto; }
    public void setMonto(Double monto) { this.monto = monto; }
}
