package com.banco.gestorbancario.mapper;

import com.banco.gestorbancario.dto.response.TransaccionDTO;
import com.banco.gestorbancario.entidad.Transaccion;

public class TransaccionMapper {

    public static TransaccionDTO toDTO(Transaccion entidad) {
        if (entidad == null) return null;

        TransaccionDTO dto = new TransaccionDTO();
        dto.setId(entidad.getId());
        dto.setTipo(entidad.getTipo() != null ? entidad.getTipo().name() : null);
        dto.setMonto(entidad.getMonto());
        dto.setFecha(entidad.getFecha() != null ? entidad.getFecha().toString() : null);

        if (entidad.getCuentaOrigen() != null) {
            dto.setCuentaOrigenId(entidad.getCuentaOrigen().getId());
        }

        if (entidad.getCuentaDestino() != null) {
            dto.setCuentaDestinoId(entidad.getCuentaDestino().getId());
        }

        return dto;
    }
}

