package com.spartangym.rutinas.controller;

import com.spartangym.rutinas.dto.AsignacionRutinaCreateDTO;
import com.spartangym.rutinas.dto.AsignacionRutinaDTO;
import com.spartangym.rutinas.dto.RutinaCreateDTO;
import com.spartangym.rutinas.dto.RutinaDTO;
import com.spartangym.rutinas.dto.RutinaEjercicioCreateDTO;
import com.spartangym.rutinas.dto.RutinaEjercicioDTO;
import com.spartangym.rutinas.service.RutinaService;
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
@RequestMapping("/api/v1/rutinas")
@Tag(name = "Rutinas", description = "Gestion de rutinas, ejercicios y asignaciones")
public class RutinaController {

    private final RutinaService service;

    public RutinaController(RutinaService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar rutinas", description = "Obtiene todas las rutinas registradas.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Rutinas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen rutinas registradas")
    })
    public ResponseEntity<List<RutinaDTO>> listar() {
        List<RutinaDTO> rutinas = service.listarRutinas();

        if (rutinas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(rutinas);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar rutina por ID", description = "Obtiene una rutina por su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Rutina encontrada"),
            @ApiResponse(responseCode = "404", description = "Rutina no encontrada")
    })
    public ResponseEntity<RutinaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<RutinaDTO> rutina = service.buscarRutinaPorId(id);

        if (rutina.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(rutina.get());
    }

    @GetMapping("/entrenador/{entrenadorId}")
    @Operation(summary = "Buscar rutinas por entrenador", description = "Lista rutinas creadas por un entrenador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Rutinas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen rutinas para el entrenador")
    })
    public ResponseEntity<List<RutinaDTO>> buscarPorEntrenador(@PathVariable Integer entrenadorId) {
        List<RutinaDTO> rutinas = service.buscarRutinasPorEntrenador(entrenadorId);

        if (rutinas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(rutinas);
    }

    @GetMapping("/nivel/{nivel}")
    @Operation(summary = "Buscar rutinas por nivel", description = "Filtra rutinas por nivel de dificultad.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Rutinas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen rutinas para el nivel")
    })
    public ResponseEntity<List<RutinaDTO>> buscarPorNivel(@PathVariable String nivel) {
        List<RutinaDTO> rutinas = service.buscarRutinasPorNivel(nivel);

        if (rutinas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(rutinas);
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Buscar rutinas por estado", description = "Filtra rutinas por estado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Rutinas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen rutinas con ese estado")
    })
    public ResponseEntity<List<RutinaDTO>> buscarPorEstado(@PathVariable String estado) {
        List<RutinaDTO> rutinas = service.buscarRutinasPorEstado(estado);

        if (rutinas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(rutinas);
    }

    @PostMapping
    @Operation(summary = "Crear rutina", description = "Registra una nueva rutina.")
    @ApiResponse(responseCode = "201", description = "Rutina creada correctamente")
    public ResponseEntity<RutinaDTO> crear(@Valid @RequestBody RutinaCreateDTO dto) {
        RutinaDTO nueva = service.crearRutina(dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar rutina", description = "Actualiza una rutina existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Rutina actualizada"),
            @ApiResponse(responseCode = "404", description = "Rutina no encontrada")
    })
    public ResponseEntity<RutinaDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody RutinaCreateDTO dto) {
        Optional<RutinaDTO> rutina = service.actualizarRutina(id, dto);

        if (rutina.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(rutina.get());
    }

    @PutMapping("/{id}/activar")
    @Operation(summary = "Activar rutina", description = "Cambia una rutina al estado activo.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Rutina activada"),
            @ApiResponse(responseCode = "404", description = "Rutina no encontrada")
    })
    public ResponseEntity<RutinaDTO> activar(@PathVariable Integer id) {
        Optional<RutinaDTO> rutina = service.activarRutina(id);

        if (rutina.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(rutina.get());
    }

    @PutMapping("/{id}/desactivar")
    @Operation(summary = "Desactivar rutina", description = "Cambia una rutina al estado inactivo.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Rutina desactivada"),
            @ApiResponse(responseCode = "404", description = "Rutina no encontrada")
    })
    public ResponseEntity<RutinaDTO> desactivar(@PathVariable Integer id) {
        Optional<RutinaDTO> rutina = service.desactivarRutina(id);

        if (rutina.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(rutina.get());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar rutina", description = "Elimina una rutina por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Rutina eliminada"),
            @ApiResponse(responseCode = "404", description = "Rutina no encontrada")
    })
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminarRutina(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{rutinaId}/ejercicios")
    @Operation(summary = "Agregar ejercicio a rutina", description = "Agrega un ejercicio dentro de una rutina.")
    @ApiResponse(responseCode = "201", description = "Ejercicio agregado correctamente")
    public ResponseEntity<RutinaEjercicioDTO> agregarEjercicio(@PathVariable Integer rutinaId, @Valid @RequestBody RutinaEjercicioCreateDTO dto) {
        RutinaEjercicioDTO detalle = service.agregarEjercicioARutina(rutinaId, dto);
        return ResponseEntity.status(201).body(detalle);
    }

    @GetMapping("/{rutinaId}/ejercicios")
    @Operation(summary = "Listar ejercicios de rutina", description = "Obtiene ejercicios asociados a una rutina.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Ejercicios encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen ejercicios en la rutina")
    })
    public ResponseEntity<List<RutinaEjercicioDTO>> listarEjerciciosDeRutina(@PathVariable Integer rutinaId) {
        List<RutinaEjercicioDTO> detalles = service.listarEjerciciosDeRutina(rutinaId);

        if (detalles.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(detalles);
    }

    @DeleteMapping("/ejercicios/{detalleId}")
    @Operation(summary = "Eliminar ejercicio de rutina", description = "Elimina un ejercicio asignado a una rutina.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Ejercicio eliminado"),
            @ApiResponse(responseCode = "404", description = "Ejercicio no encontrado")
    })
    public ResponseEntity<Void> eliminarEjercicioDeRutina(@PathVariable Integer detalleId) {
        boolean eliminado = service.eliminarEjercicioDeRutina(detalleId);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{rutinaId}/asignar")
    @Operation(summary = "Asignar rutina", description = "Asigna una rutina a un usuario.")
    @ApiResponse(responseCode = "201", description = "Rutina asignada correctamente")
    public ResponseEntity<AsignacionRutinaDTO> asignarRutina(@PathVariable Integer rutinaId, @Valid @RequestBody AsignacionRutinaCreateDTO dto) {
        AsignacionRutinaDTO asignacion = service.asignarRutina(rutinaId, dto);
        return ResponseEntity.status(201).body(asignacion);
    }

    @GetMapping("/usuario/{usuarioId}/asignaciones")
    @Operation(summary = "Listar asignaciones por usuario", description = "Obtiene rutinas asignadas a un usuario.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Asignaciones encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen asignaciones para el usuario")
    })
    public ResponseEntity<List<AsignacionRutinaDTO>> buscarAsignacionesPorUsuario(@PathVariable Integer usuarioId) {
        List<AsignacionRutinaDTO> asignaciones = service.buscarAsignacionesPorUsuario(usuarioId);

        if (asignaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(asignaciones);
    }

    @GetMapping("/usuario/{usuarioId}/activas")
    @Operation(summary = "Listar asignaciones activas", description = "Obtiene rutinas activas asignadas a un usuario.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Asignaciones activas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen asignaciones activas")
    })
    public ResponseEntity<List<AsignacionRutinaDTO>> buscarAsignacionesActivasPorUsuario(@PathVariable Integer usuarioId) {
        List<AsignacionRutinaDTO> asignaciones = service.buscarAsignacionesActivasPorUsuario(usuarioId);

        if (asignaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(asignaciones);
    }

    @PutMapping("/asignaciones/{id}/desactivar")
    @Operation(summary = "Desactivar asignacion", description = "Desactiva una asignacion de rutina.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Asignacion desactivada"),
            @ApiResponse(responseCode = "404", description = "Asignacion no encontrada")
    })
    public ResponseEntity<AsignacionRutinaDTO> desactivarAsignacion(@PathVariable Integer id) {
        Optional<AsignacionRutinaDTO> asignacion = service.desactivarAsignacion(id);

        if (asignacion.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(asignacion.get());
    }
}
