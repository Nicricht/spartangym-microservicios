package com.spartangym.finanzas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MembresiaCreateDTO {

    private Integer usuarioId;
    private Integer planId;
    private LocalDate fechaInicio;
}