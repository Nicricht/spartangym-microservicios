package com.spartangym.autentificacion.dto;

import com.spartangym.autentificacion.model.Rol;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseDTO {

    private Integer usuarioId;
    private String nombre;
    private String email;
    private Rol rol;
    private String token;
}