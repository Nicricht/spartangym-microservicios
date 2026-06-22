package com.spartangym.finanzas.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BoletaDTO {

    private Integer id;
    private Integer pagoId;
    private String folio;
    private Double total;
    private LocalDateTime fechaEmision;
}