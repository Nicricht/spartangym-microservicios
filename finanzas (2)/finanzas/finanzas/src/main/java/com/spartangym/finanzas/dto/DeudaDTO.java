package com.spartangym.finanzas.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class DeudaDTO {

    private Integer id;
    private Integer usuarioId;
    private Double monto;
    private String descripcion;
    private String estado;
    private LocalDate fechaVencimiento;
}