package com.spartangym.finanzas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PagoCreateDTO {

    @NotNull(message = "El usuario es obligatorio")
    private Integer usuarioId;

    @NotNull(message = "El plan es obligatorio")
    private Integer planId;

    @NotBlank(message = "El método de pago es obligatorio")
    private String metodoPago;
}