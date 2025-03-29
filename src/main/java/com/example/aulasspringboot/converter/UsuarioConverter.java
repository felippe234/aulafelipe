package com.example.aulasspringboot.converter;

import com.example.aulasspringboot.dto.UsuarioUpdateDto;
import com.example.aulasspringboot.entity.Usuario;

public class UsuarioConverter {
	
	public static UsuarioUpdateDto toDTO(Usuario usuario) {
        return new UsuarioUpdateDto(usuario.getId(), usuario.getNome());
    }

    public static Usuario toEntity(UsuarioUpdateDto dto) {
        Usuario usuario = new Usuario();
        usuario.setId(dto.getId());
        usuario.setNome(dto.getNome());
        
        return usuario;
    }

}
