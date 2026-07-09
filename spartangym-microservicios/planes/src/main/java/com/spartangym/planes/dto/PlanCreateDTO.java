package com.spartangym.planes.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
@Schema(description = "Datos para crear un plan", example = "{\"nombre\":\"Plan mensual\",\"descripcion\":\"Acceso completo por 30 días\",\"precio\":29990,\"duracionDias\":30}")
public class PlanCreateDTO {

    @NotBlank(message = "El nombre del plan es obligatorio")
    private String nombre;

    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @PositiveOrZero(message = "El precio no puede ser negativo")
    private Double precio;

    @NotNull(message = "La duración en días es obligatoria")
    @Positive(message = "La duración debe ser mayor que cero")
    private Integer duracionDias;
}
