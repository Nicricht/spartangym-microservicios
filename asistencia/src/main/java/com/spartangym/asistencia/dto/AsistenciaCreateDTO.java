package com.spartangym.asistencia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AsistenciaCreateDTO {

    @NotNull(message = "El usuario es obligatorio")
    private Integer usuarioId;

    @NotBlank(message = "El tipo de asistencia es obligatorio")
    private String tipo;

    private Integer reservaId;
}