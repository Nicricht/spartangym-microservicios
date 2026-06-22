package com.spartangym.finanzas.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PagoDTO {

    private Integer id;
    private Integer usuarioId;
    private Integer planId;
    private Double monto;
    private String metodoPago;
    private String estado;
    private LocalDateTime fechaPago;
}