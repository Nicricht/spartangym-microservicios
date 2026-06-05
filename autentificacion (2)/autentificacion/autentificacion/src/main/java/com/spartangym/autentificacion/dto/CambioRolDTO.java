package com.spartangym.autentificacion.dto;

import com.spartangym.autentificacion.model.Rol;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CambioRolDTO {

    @NotNull(message = "El rol es obligatorio")
    private Rol rol;
}