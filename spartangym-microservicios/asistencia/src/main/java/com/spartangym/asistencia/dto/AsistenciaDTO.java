package com.spartangym.asistencia.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AsistenciaDTO {

    private Integer id;
    private Integer usuarioId;
    private LocalDate fecha;
    private LocalTime horaEntrada;
    private LocalTime horaSalida;
    private String tipo;
    private Integer reservaId;
    private String estado;
}