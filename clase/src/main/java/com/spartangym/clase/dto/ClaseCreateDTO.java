package com.spartangym.clase.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ClaseCreateDTO {

    @NotBlank(message = "El nombre de la clase es obligatorio")
    private String nombre;

    private String descripcion;

    @NotBlank(message = "La categoría es obligatoria")
    private String categoria;

    @NotNull(message = "El instructor es obligatorio")
    private Integer instructorId;

    @NotNull(message = "La capacidad máxima es obligatoria")
    @Positive(message = "La capacidad debe ser mayor que cero")
    private Integer capacidadMaxima;
}