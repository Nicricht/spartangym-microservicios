package com.spartangym.reservas.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ReservaCreateDTO {

    @NotNull(message = "El usuario es obligatorio")
    private Integer usuarioId;

    @NotNull(message = "La clase es obligatoria")
    private Integer claseId;

    @NotNull(message = "La fecha de reserva es obligatoria")
    private LocalDate fechaReserva;
}