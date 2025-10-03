package com.banco.gestorbancario.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class CuentaCreateDTO {

    @NotBlank(message = "El número de cuenta es obligatorio")
    private String numeroCuenta;

    @NotNull(message = "El saldo inicial es obligatorio")
    @PositiveOrZero(message = "El saldo debe ser >= 0")
    private Double saldo;

    @NotNull(message = "El usuarioId es obligatorio")
    private Long usuarioId;

    // getters y setters
}
