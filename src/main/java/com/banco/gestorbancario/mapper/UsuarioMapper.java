package com.banco.gestorbancario.mapper;

import com.banco.gestorbancario.dto.response.UsuarioDTO;
import com.banco.gestorbancario.entidad.Usuario;

public class UsuarioMapper {

    public static UsuarioDTO toDTO(Usuario entidad) {
        if (entidad == null) return null;

        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(entidad.getId());
        dto.setNombre(entidad.getNombre());
        dto.setCorreo(entidad.getCorreo());
        dto.setTelefono(entidad.getTelefono());
        return dto;
    }

    public static Usuario toEntity(UsuarioDTO dto) {
        if (dto == null) return null;

        Usuario entidad = new Usuario();
        entidad.setId(dto.getId());
        entidad.setNombre(dto.getNombre());
        entidad.setCorreo(dto.getCorreo());
        entidad.setTelefono(dto.getTelefono());
        return entidad;
    }
}
