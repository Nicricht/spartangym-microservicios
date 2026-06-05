package com.spartangym.rutinas.dto;

import lombok.Data;

@Data
public class RutinaDTO {

    private Integer id;
    private String nombre;
    private String objetivo;
    private String nivel;
    private Integer entrenadorId;
    private String estado;
}