package com.spartangym.finanzas.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Datos para registrar un pago", example = "{\"usuarioId\":1,\"planId\":2,\"metodoPago\":\"TARJETA\"}")
public class PagoCreateDTO {

    @NotNull(message = "El usuario es obligatorio")
    private Integer usuarioId;

    @NotNull(message = "El plan es obligatorio")
    private Integer planId;

    @NotBlank(message = "El método de pago es obligatorio")
    private String metodoPago;
}
