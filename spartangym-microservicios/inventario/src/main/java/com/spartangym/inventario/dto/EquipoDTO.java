package com.spartangym.inventario.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EquipoDTO {

    private Integer id;
    private String nombre;
    private String zona;
    private String estado;
    private LocalDate fechaCompra;
}
