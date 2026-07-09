package com.spartangym.resenas.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Datos para crear una reseña", example = "{\"usuarioId\":1,\"claseId\":2,\"profesorId\":null,\"tipoResena\":\"CLASE\",\"calificacion\":5,\"comentario\":\"Excelente clase\"}")
public class ResenaCreateDTO {

    @NotNull(message = "El usuario es obligatorio")
    private Integer usuarioId;

    private Integer claseId;

    private Integer profesorId;

    @NotBlank(message = "El tipo de reseña es obligatorio")
    private String tipoResena;

    @NotNull(message = "La calificación es obligatoria")
    @Min(value = 1, message = "La calificación mínima es 1")
    @Max(value = 5, message = "La calificación máxima es 5")
    private Integer calificacion;

    @NotBlank(message = "El comentario es obligatorio")
    private String comentario;
}
