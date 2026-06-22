package com.spartangym.notificaciones.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificacionDTO {

    private Integer id;
    private Integer usuarioId;
    private String titulo;
    private String mensaje;
    private String canal;
    private String estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaLectura;
}
