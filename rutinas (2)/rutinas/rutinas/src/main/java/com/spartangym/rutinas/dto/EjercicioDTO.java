package com.spartangym.rutinas.dto;

import lombok.Data;

@Data
public class EjercicioDTO {

    private Integer id;
    private String nombre;
    private String grupoMuscular;
    private String descripcion;
    private String estado;
}