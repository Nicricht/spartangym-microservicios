package com.spartangym.resenas.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UsuarioDTO {

    private Integer id;
    private String nombre;
    private String email;
    private String rol;
    private String estado;
    private LocalDateTime fechaCreacion;
}