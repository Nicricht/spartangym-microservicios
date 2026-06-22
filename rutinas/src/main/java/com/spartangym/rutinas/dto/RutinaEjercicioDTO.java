package com.spartangym.rutinas.dto;

import lombok.Data;

@Data
public class RutinaEjercicioDTO {

    private Integer id;
    private Integer rutinaId;
    private Integer ejercicioId;
    private Integer series;
    private Integer repeticiones;
    private Integer descansoSegundos;
}