package com.spartangym.clase.dto;

import lombok.Data;

@Data
public class DisponibilidadClaseDTO {

    private Integer claseId;
    private String nombreClase;
    private Integer cuposDisponibles;
    private Boolean disponible;
}