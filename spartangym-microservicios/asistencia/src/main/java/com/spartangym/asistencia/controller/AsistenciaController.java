package com.spartangym.asistencia.controller;

import com.spartangym.asistencia.dto.AsistenciaCreateDTO;
import com.spartangym.asistencia.dto.AsistenciaDTO;
import com.spartangym.asistencia.service.AsistenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Tag(name = "Asistencias", description = "Endpoints para registrar y consultar check-in/check-out")
@RestController
@RequestMapping("/api/v1/asistencias")
public class AsistenciaController {

    private final AsistenciaService service;

    public AsistenciaController(AsistenciaService service) {
        this.service = service;
    }

    @Operation(summary = "Listar asistencias", description = "Obtiene todos los registros de asistencia")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Asistencias encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen asistencias")
    })
    @GetMapping
    public ResponseEntity<List<AsistenciaDTO>> listar() {
        List<AsistenciaDTO> asistencias = service.listar();
        if (asistencias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(asistencias);
    }

    @Operation(summary = "Buscar asistencia por ID", description = "Obtiene un registro de asistencia especifico")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Asistencia encontrada"),
            @ApiResponse(responseCode = "404", description = "Asistencia no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AsistenciaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<AsistenciaDTO> asistencia = service.buscarPorId(id);
        if (asistencia.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(asistencia.get());
    }

    @Operation(summary = "Buscar asistencias por usuario", description = "Lista asistencias de un usuario")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Asistencias encontradas"),
            @ApiResponse(responseCode = "204", description = "No hay asistencias para el usuario")
    })
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<AsistenciaDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<AsistenciaDTO> asistencias = service.buscarPorUsuario(usuarioId);
        if (asistencias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(asistencias);
    }

    @Operation(summary = "Buscar asistencias por fecha", description = "Lista asistencias registradas en una fecha")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Asistencias encontradas"),
            @ApiResponse(responseCode = "204", description = "No hay asistencias en esa fecha")
    })
    @GetMapping("/fecha/{fecha}")
    public ResponseEntity<List<AsistenciaDTO>> buscarPorFecha(@PathVariable LocalDate fecha) {
        List<AsistenciaDTO> asistencias = service.buscarPorFecha(fecha);
        if (asistencias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(asistencias);
    }

    @Operation(summary = "Registrar check-in", description = "Registra la entrada de un usuario al gimnasio")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Check-in registrado"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos")
    })
    @PostMapping("/check-in")
    public ResponseEntity<AsistenciaDTO> checkIn(@Valid @RequestBody AsistenciaCreateDTO dto) {
        AsistenciaDTO asistencia = service.checkIn(dto);
        return ResponseEntity.status(201).body(asistencia);
    }

    @Operation(summary = "Registrar check-out", description = "Registra la salida de un usuario")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Check-out registrado"),
            @ApiResponse(responseCode = "404", description = "Asistencia no encontrada")
    })
    @PutMapping("/{id}/check-out")
    public ResponseEntity<AsistenciaDTO> checkOut(@PathVariable Integer id) {
        Optional<AsistenciaDTO> asistencia = service.checkOut(id);
        if (asistencia.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(asistencia.get());
    }
}
