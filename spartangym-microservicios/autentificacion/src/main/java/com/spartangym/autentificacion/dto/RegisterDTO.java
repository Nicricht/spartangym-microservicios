package com.spartangym.autentificacion.dto;

import com.spartangym.autentificacion.model.Rol;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(description = "Datos para registrar un usuario", example = "{\"nombre\":\"Ana Perez\",\"email\":\"ana@correo.cl\",\"password\":\"Clave123\",\"rol\":\"SOCIO\"}")
public class RegisterDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Email(message = "El email debe tener un formato válido")
    @NotBlank(message = "El email es obligatorio")
    private String email;

    @NotBlank(message = "La contraseña es obligatoria")
    private String password;

    private Rol rol;
}
