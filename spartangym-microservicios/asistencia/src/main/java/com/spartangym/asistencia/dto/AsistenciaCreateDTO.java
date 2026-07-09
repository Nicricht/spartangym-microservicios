package com.spartangym.asistencia.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Datos para registrar asistencia", example = "{\"usuarioId\":1,\"tipo\":\"CLASE\",\"reservaId\":5}")
public class AsistenciaCreateDTO {

    @NotNull(message = "El usuario es obligatorio")
    private Integer usuarioId;

    @NotBlank(message = "El tipo de asistencia es obligatorio")
    private String tipo;

    private Integer reservaId;
}
