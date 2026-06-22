package com.spartangym.autentificacion.dto;

import com.spartangym.autentificacion.model.Rol;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UsuarioDTO {

    private Integer id;
    private String nombre;
    private String email;
    private Rol rol;
    private String estado;
    private LocalDateTime fechaCreacion;
}