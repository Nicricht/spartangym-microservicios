package com.spartangym.autentificacion.dto;

import com.spartangym.autentificacion.model.Rol;
import lombok.Data;

@Data
public class UsuarioResumenDTO {

    private Integer id;
    private String nombre;
    private String email;
    private Rol rol;
    private String estado;
}