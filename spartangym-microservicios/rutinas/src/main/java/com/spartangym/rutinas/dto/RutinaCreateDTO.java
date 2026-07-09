package com.spartangym.rutinas.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Datos para crear una rutina", example = "{\"nombre\":\"Fuerza inicial\",\"objetivo\":\"Aumentar fuerza\",\"nivel\":\"PRINCIPIANTE\",\"entrenadorId\":3}")
public class RutinaCreateDTO {

    @NotBlank(message = "El nombre de la rutina es obligatorio")
    private String nombre;

    @NotBlank(message = "El objetivo es obligatorio")
    private String objetivo;

    @NotBlank(message = "El nivel es obligatorio")
    private String nivel;

    @NotNull(message = "El entrenador es obligatorio")
    private Integer entrenadorId;
}
