package com.spartangym.clase.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class HorarioClaseDTO {

    private Integer id;
    private Integer claseId;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String sala;
    private String estado;
}