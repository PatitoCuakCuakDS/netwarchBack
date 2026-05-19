package com.example.netwatch_backend.dto;

import com.example.netwatch_backend.entities.Usuario;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {
//archivo para ocultar la contraseña en el post
    private int id;
    private String nombre;
    private String email;
    private String rol;
    private int puntos;
    private int nivel;

    public static UsuarioDTO fromUsuario(Usuario usuario) {
        return new UsuarioDTO(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getRol().name(),
                usuario.getPuntos(),
                usuario.getNivel()
        );
    }
}