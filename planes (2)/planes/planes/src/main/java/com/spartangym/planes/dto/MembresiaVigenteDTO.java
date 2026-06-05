package com.spartangym.planes.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MembresiaVigenteDTO {

    private Integer usuarioId;
    private Boolean vigente;
    private Integer planId;
    private String nombrePlan;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
}