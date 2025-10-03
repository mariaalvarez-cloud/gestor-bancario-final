package com.banco.gestorbancario.mapper;

import com.banco.gestorbancario.dto.response.CuentaDTO;
import com.banco.gestorbancario.entidad.CuentaBancaria;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Convierte entre Entidad y DTO de Cuenta.
 */
public class CuentaMapper {

    public static CuentaBancaria toEntity(CuentaDTO dto) {
        if (dto == null) return null;

        CuentaBancaria c = new CuentaBancaria();
        c.setId(dto.getId());
        c.setNumeroCuenta(dto.getNumeroCuenta());
        c.setSaldo(dto.getSaldo());
        // Nota: el usuario se mapea aparte en el servicio
        return c;
    }

    public static CuentaDTO toDTO(CuentaBancaria cuenta) {
        if (cuenta == null) return null;

        CuentaDTO dto = new CuentaDTO();
        dto.setId(cuenta.getId());
        dto.setNumeroCuenta(cuenta.getNumeroCuenta());
        dto.setSaldo(cuenta.getSaldo());
        dto.setUsuarioId(cuenta.getUsuario() != null ? cuenta.getUsuario().getId() : null);
        return dto;
    }

    public static List<CuentaDTO> toDTOList(List<CuentaBancaria> cuentas) {
        if (cuentas == null) return null;
        return cuentas.stream().map(CuentaMapper::toDTO).collect(Collectors.toList());
    }
}
