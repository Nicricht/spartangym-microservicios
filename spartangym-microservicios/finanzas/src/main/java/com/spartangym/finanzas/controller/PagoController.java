package com.spartangym.finanzas.controller;

import com.spartangym.finanzas.dto.PagoCreateDTO;
import com.spartangym.finanzas.dto.PagoDTO;
import com.spartangym.finanzas.service.FinanzasService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/pagos")
@Tag(name = "Pagos", description = "Gestion de pagos del gimnasio")
public class PagoController {

    private final FinanzasService service;

    public PagoController(FinanzasService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar pagos", description = "Obtiene todos los pagos registrados.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pagos encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen pagos registrados")
    })
    public ResponseEntity<List<PagoDTO>> listar() {
        List<PagoDTO> pagos = service.listarPagos();

        if (pagos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(pagos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar pago por ID", description = "Obtiene un pago segun su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pago encontrado"),
            @ApiResponse(responseCode = "404", description = "Pago no encontrado")
    })
    public ResponseEntity<PagoDTO> buscarPorId(@PathVariable Integer id) {
        Optional<PagoDTO> pago = service.buscarPagoPorId(id);

        if (pago.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(pago.get());
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Buscar pagos por usuario", description = "Lista los pagos asociados a un usuario.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pagos encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen pagos para el usuario")
    })
    public ResponseEntity<List<PagoDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<PagoDTO> pagos = service.buscarPagosPorUsuario(usuarioId);

        if (pagos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(pagos);
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Buscar pagos por estado", description = "Filtra pagos por estado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pagos encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen pagos con ese estado")
    })
    public ResponseEntity<List<PagoDTO>> buscarPorEstado(@PathVariable String estado) {
        List<PagoDTO> pagos = service.buscarPagosPorEstado(estado);

        if (pagos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(pagos);
    }

    @PostMapping
    @Operation(summary = "Registrar pago", description = "Registra un nuevo pago.")
    @ApiResponse(responseCode = "201", description = "Pago registrado correctamente")
    public ResponseEntity<PagoDTO> registrar(@Valid @RequestBody PagoCreateDTO dto) {
        PagoDTO pago = service.registrarPago(dto);
        return ResponseEntity.status(201).body(pago);
    }

    @PutMapping("/{id}/anular")
    @Operation(summary = "Anular pago", description = "Anula un pago existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pago anulado"),
            @ApiResponse(responseCode = "404", description = "Pago no encontrado")
    })
    public ResponseEntity<PagoDTO> anular(@PathVariable Integer id) {
        Optional<PagoDTO> pago = service.anularPago(id);

        if (pago.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(pago.get());
    }
}
