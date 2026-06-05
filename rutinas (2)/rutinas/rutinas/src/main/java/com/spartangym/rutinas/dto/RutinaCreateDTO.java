package com.spartangym.rutinas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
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