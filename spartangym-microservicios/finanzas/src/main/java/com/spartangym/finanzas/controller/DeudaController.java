package com.spartangym.finanzas.controller;

import com.spartangym.finanzas.dto.DeudaCreateDTO;
import com.spartangym.finanzas.dto.DeudaDTO;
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
@RequestMapping("/api/v1/deudas")
@Tag(name = "Deudas", description = "Gestion de deudas y pagos pendientes")
public class DeudaController {

    private final FinanzasService service;

    public DeudaController(FinanzasService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar deudas", description = "Obtiene todas las deudas registradas.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Deudas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen deudas registradas")
    })
    public ResponseEntity<List<DeudaDTO>> listar() {
        List<DeudaDTO> deudas = service.listarDeudas();

        if (deudas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(deudas);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar deuda por ID", description = "Obtiene una deuda especifica por su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Deuda encontrada"),
            @ApiResponse(responseCode = "404", description = "Deuda no encontrada")
    })
    public ResponseEntity<DeudaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<DeudaDTO> deuda = service.buscarDeudaPorId(id);

        if (deuda.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(deuda.get());
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Buscar deudas por usuario", description = "Lista deudas asociadas a un usuario.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Deudas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen deudas para el usuario")
    })
    public ResponseEntity<List<DeudaDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<DeudaDTO> deudas = service.buscarDeudasPorUsuario(usuarioId);

        if (deudas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(deudas);
    }

    @GetMapping("/usuario/{usuarioId}/pendientes")
    @Operation(summary = "Buscar deudas pendientes", description = "Lista deudas pendientes de un usuario.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Deudas pendientes encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen deudas pendientes")
    })
    public ResponseEntity<List<DeudaDTO>> buscarPendientesPorUsuario(@PathVariable Integer usuarioId) {
        List<DeudaDTO> deudas = service.buscarDeudasPendientesPorUsuario(usuarioId);

        if (deudas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(deudas);
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Buscar deudas por estado", description = "Filtra deudas por estado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Deudas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen deudas con ese estado")
    })
    public ResponseEntity<List<DeudaDTO>> buscarPorEstado(@PathVariable String estado) {
        List<DeudaDTO> deudas = service.buscarDeudasPorEstado(estado);

        if (deudas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(deudas);
    }

    @PostMapping
    @Operation(summary = "Crear deuda", description = "Registra una nueva deuda.")
    @ApiResponse(responseCode = "201", description = "Deuda creada correctamente")
    public ResponseEntity<DeudaDTO> crear(@Valid @RequestBody DeudaCreateDTO dto) {
        DeudaDTO deuda = service.crearDeuda(dto);
        return ResponseEntity.status(201).body(deuda);
    }

    @PutMapping("/{id}/pagar")
    @Operation(summary = "Pagar deuda", description = "Marca una deuda como pagada.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Deuda pagada"),
            @ApiResponse(responseCode = "404", description = "Deuda no encontrada")
    })
    public ResponseEntity<DeudaDTO> pagar(@PathVariable Integer id) {
        Optional<DeudaDTO> deuda = service.pagarDeuda(id);

        if (deuda.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(deuda.get());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar deuda", description = "Elimina una deuda por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Deuda eliminada"),
            @ApiResponse(responseCode = "404", description = "Deuda no encontrada")
    })
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminada = service.eliminarDeuda(id);

        if (!eliminada) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
