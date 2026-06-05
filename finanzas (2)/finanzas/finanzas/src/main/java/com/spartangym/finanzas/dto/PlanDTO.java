package com.spartangym.finanzas.dto;

import lombok.Data;

@Data
public class PlanDTO {

    private Integer id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer duracionDias;
    private String estado;
}