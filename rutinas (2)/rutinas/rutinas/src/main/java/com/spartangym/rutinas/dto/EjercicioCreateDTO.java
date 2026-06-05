package com.spartangym.rutinas.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EjercicioCreateDTO {

    @NotBlank(message = "El nombre del ejercicio es obligatorio")
    private String nombre;

    @NotBlank(message = "El grupo muscular es obligatorio")
    private String grupoMuscular;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;
}