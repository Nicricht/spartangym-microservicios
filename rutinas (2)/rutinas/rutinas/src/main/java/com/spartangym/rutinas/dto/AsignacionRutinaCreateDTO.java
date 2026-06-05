package com.spartangym.rutinas.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AsignacionRutinaCreateDTO {

    @NotNull(message = "El usuario es obligatorio")
    private Integer usuarioId;
}