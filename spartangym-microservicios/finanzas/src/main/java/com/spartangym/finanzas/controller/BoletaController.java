package com.spartangym.finanzas.controller;

import com.spartangym.finanzas.dto.BoletaDTO;
import com.spartangym.finanzas.service.FinanzasService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/boletas")
@Tag(name = "Boletas", description = "Consulta de boletas generadas por pagos")
public class BoletaController {

    private final FinanzasService service;

    public BoletaController(FinanzasService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar boletas", description = "Obtiene todas las boletas registradas.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Boletas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen boletas registradas")
    })
    public ResponseEntity<List<BoletaDTO>> listar() {
        List<BoletaDTO> boletas = service.listarBoletas();

        if (boletas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(boletas);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar boleta por ID", description = "Obtiene una boleta por su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Boleta encontrada"),
            @ApiResponse(responseCode = "404", description = "Boleta no encontrada")
    })
    public ResponseEntity<BoletaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<BoletaDTO> boleta = service.buscarBoletaPorId(id);

        if (boleta.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(boleta.get());
    }

    @GetMapping("/pago/{pagoId}")
    @Operation(summary = "Buscar boleta por pago", description = "Obtiene la boleta asociada a un pago.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Boleta encontrada"),
            @ApiResponse(responseCode = "404", description = "Boleta no encontrada")
    })
    public ResponseEntity<BoletaDTO> buscarPorPago(@PathVariable Integer pagoId) {
        Optional<BoletaDTO> boleta = service.buscarBoletaPorPago(pagoId);

        if (boleta.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(boleta.get());
    }
}
