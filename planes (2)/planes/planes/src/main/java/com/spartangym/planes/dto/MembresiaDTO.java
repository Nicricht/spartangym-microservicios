package com.spartangym.planes.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MembresiaDTO {

    private Integer id;
    private Integer usuarioId;
    private Integer planId;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String estado;
}