package com.spartangym.rutinas.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class RutinaEjercicioCreateDTO {

    @NotNull(message = "El ejercicio es obligatorio")
    private Integer ejercicioId;

    @NotNull(message = "Las series son obligatorias")
    @Positive(message = "Las series deben ser mayor que cero")
    private Integer series;

    @NotNull(message = "Las repeticiones son obligatorias")
    @Positive(message = "Las repeticiones deben ser mayor que cero")
    private Integer repeticiones;

    @PositiveOrZero(message = "El descanso no puede ser negativo")
    private Integer descansoSegundos;
}