package com.spartangym.inventario.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MantencionDTO {

    private Integer id;
    private Integer equipoId;
    private LocalDate fecha;
    private String descripcion;
    private Double costo;
    private String estado;
}
