package com.spartangym.asistencia.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ReservaDTO {

    private Integer id;
    private Integer usuarioId;
    private Integer claseId;
    private LocalDate fechaReserva;
    private String estado;
    private LocalDateTime fechaCreacion;
}