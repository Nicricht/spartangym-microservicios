package com.spartangym.finanzas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificacionCreateDTO {

    private Integer usuarioId;
    private String titulo;
    private String mensaje;
    private String canal;
}