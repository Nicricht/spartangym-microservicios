package com.spartangym.reservas.controller;

import com.spartangym.reservas.dto.ReservaCreateDTO;
import com.spartangym.reservas.dto.ReservaDTO;
import com.spartangym.reservas.service.ReservaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Reservas", description = "Endpoints para gestionar reservas de clases")
@RestController
@RequestMapping("/api/v1/reservas")
public class ReservaController {

    private final ReservaService service;

    public ReservaController(ReservaService service) {
        this.service = service;
    }

    @Operation(summary = "Listar reservas", description = "Obtiene todas las reservas registradas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reservas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen reservas")
    })
    @GetMapping
    public ResponseEntity<List<ReservaDTO>> listar() {
        List<ReservaDTO> reservas = service.listar();
        if (reservas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(reservas);
    }

    @Operation(summary = "Buscar reserva por ID", description = "Busca una reserva especifica")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reserva encontrada"),
            @ApiResponse(responseCode = "404", description = "Reserva no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ReservaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<ReservaDTO> reserva = service.buscarPorId(id);
        if (reserva.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(reserva.get());
    }

    @Operation(summary = "Buscar reservas por usuario", description = "Lista reservas asociadas a un usuario")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reservas encontradas"),
            @ApiResponse(responseCode = "204", description = "El usuario no tiene reservas")
    })
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<ReservaDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<ReservaDTO> reservas = service.buscarPorUsuario(usuarioId);
        if (reservas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(reservas);
    }

    @Operation(summary = "Buscar reservas por clase", description = "Lista reservas asociadas a una clase")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reservas encontradas"),
            @ApiResponse(responseCode = "204", description = "La clase no tiene reservas")
    })
    @GetMapping("/clase/{claseId}")
    public ResponseEntity<List<ReservaDTO>> buscarPorClase(@PathVariable Integer claseId) {
        List<ReservaDTO> reservas = service.buscarPorClase(claseId);
        if (reservas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(reservas);
    }

    @Operation(summary = "Crear reserva", description = "Crea una nueva reserva de clase")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Reserva creada"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos")
    })
    @PostMapping
    public ResponseEntity<ReservaDTO> crear(@Valid @RequestBody ReservaCreateDTO dto) {
        ReservaDTO nueva = service.crear(dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @Operation(summary = "Cancelar reserva", description = "Cancela una reserva existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reserva cancelada"),
            @ApiResponse(responseCode = "404", description = "Reserva no encontrada")
    })
    @PutMapping("/{id}/cancelar")
    public ResponseEntity<ReservaDTO> cancelar(@PathVariable Integer id) {
        Optional<ReservaDTO> reserva = service.cancelar(id);
        if (reserva.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(reserva.get());
    }

    @Operation(summary = "Eliminar reserva", description = "Elimina una reserva por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Reserva eliminada"),
            @ApiResponse(responseCode = "404", description = "Reserva no encontrada")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminar(id);
        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
