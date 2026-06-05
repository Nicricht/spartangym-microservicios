package com.spartangym.planes.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class MembresiaCreateDTO {

    @NotNull(message = "El usuario es obligatorio")
    private Integer usuarioId;

    @NotNull(message = "El plan es obligatorio")
    private Integer planId;

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fechaInicio;
}