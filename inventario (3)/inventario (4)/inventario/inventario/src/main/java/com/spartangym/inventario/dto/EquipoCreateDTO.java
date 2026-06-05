package com.spartangym.inventario.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EquipoCreateDTO {

    @NotBlank(message = "El nombre del equipo es obligatorio")
    private String nombre;

    @NotBlank(message = "La zona es obligatoria")
    private String zona;

    private LocalDate fechaCompra;
}