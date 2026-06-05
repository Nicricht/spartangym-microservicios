package com.spartangym.resenas.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResenaDTO {

    private Integer id;
    private Integer usuarioId;
    private Integer claseId;
    private Integer profesorId;
    private String tipoResena;
    private Integer calificacion;
    private String comentario;
    private String estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
}