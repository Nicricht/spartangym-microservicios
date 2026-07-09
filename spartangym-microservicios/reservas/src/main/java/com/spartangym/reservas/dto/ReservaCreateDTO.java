package com.spartangym.reservas.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
@Schema(description = "Datos para crear una reserva", example = "{\"usuarioId\":1,\"claseId\":2,\"fechaReserva\":\"2026-07-15\"}")
public class ReservaCreateDTO {

    @NotNull(message = "El usuario es obligatorio")
    private Integer usuarioId;

    @NotNull(message = "La clase es obligatoria")
    private Integer claseId;

    @NotNull(message = "La fecha de reserva es obligatoria")
    private LocalDate fechaReserva;
}
