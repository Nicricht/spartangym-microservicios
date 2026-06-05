package com.spartangym.rutinas.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AsignacionRutinaDTO {

    private Integer id;
    private Integer rutinaId;
    private Integer usuarioId;
    private LocalDate fechaAsignacion;
    private String estado;
}