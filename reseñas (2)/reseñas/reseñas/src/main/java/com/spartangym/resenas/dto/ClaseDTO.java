package com.spartangym.resenas.dto;

import lombok.Data;

@Data
public class ClaseDTO {

    private Integer id;
    private String nombre;
    private String descripcion;
    private String categoria;
    private Integer instructorId;
    private Integer capacidadMaxima;
    private Integer cuposDisponibles;
    private String estado;
}