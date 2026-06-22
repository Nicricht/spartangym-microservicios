package com.spartangym.rutinas.controller;

import com.spartangym.rutinas.dto.AsignacionRutinaCreateDTO;
import com.spartangym.rutinas.dto.AsignacionRutinaDTO;
import com.spartangym.rutinas.dto.RutinaCreateDTO;
import com.spartangym.rutinas.dto.RutinaDTO;
import com.spartangym.rutinas.dto.RutinaEjercicioCreateDTO;
import com.spartangym.rutinas.dto.RutinaEjercicioDTO;
import com.spartangym.rutinas.service.RutinaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/rutinas")
public class RutinaController {

    private final RutinaService service;

    public RutinaController(RutinaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<RutinaDTO>> listar() {
        List<RutinaDTO> rutinas = service.listarRutinas();

        if (rutinas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(rutinas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RutinaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<RutinaDTO> rutina = service.buscarRutinaPorId(id);

        if (rutina.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(rutina.get());
    }

    @GetMapping("/entrenador/{entrenadorId}")
    public ResponseEntity<List<RutinaDTO>> buscarPorEntrenador(@PathVariable Integer entrenadorId) {
        List<RutinaDTO> rutinas = service.buscarRutinasPorEntrenador(entrenadorId);

        if (rutinas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(rutinas);
    }

    @GetMapping("/nivel/{nivel}")
    public ResponseEntity<List<RutinaDTO>> buscarPorNivel(@PathVariable String nivel) {
        List<RutinaDTO> rutinas = service.buscarRutinasPorNivel(nivel);

        if (rutinas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(rutinas);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<RutinaDTO>> buscarPorEstado(@PathVariable String estado) {
        List<RutinaDTO> rutinas = service.buscarRutinasPorEstado(estado);

        if (rutinas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(rutinas);
    }

    @PostMapping
    public ResponseEntity<RutinaDTO> crear(@Valid @RequestBody RutinaCreateDTO dto) {
        RutinaDTO nueva = service.crearRutina(dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RutinaDTO> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody RutinaCreateDTO dto
    ) {
        Optional<RutinaDTO> rutina = service.actualizarRutina(id, dto);

        if (rutina.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(rutina.get());
    }

    @PutMapping("/{id}/activar")
    public ResponseEntity<RutinaDTO> activar(@PathVariable Integer id) {
        Optional<RutinaDTO> rutina = service.activarRutina(id);

        if (rutina.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(rutina.get());
    }

    @PutMapping("/{id}/desactivar")
    public ResponseEntity<RutinaDTO> desactivar(@PathVariable Integer id) {
        Optional<RutinaDTO> rutina = service.desactivarRutina(id);

        if (rutina.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(rutina.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminarRutina(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{rutinaId}/ejercicios")
    public ResponseEntity<RutinaEjercicioDTO> agregarEjercicio(
            @PathVariable Integer rutinaId,
            @Valid @RequestBody RutinaEjercicioCreateDTO dto
    ) {
        RutinaEjercicioDTO detalle = service.agregarEjercicioARutina(rutinaId, dto);
        return ResponseEntity.status(201).body(detalle);
    }

    @GetMapping("/{rutinaId}/ejercicios")
    public ResponseEntity<List<RutinaEjercicioDTO>> listarEjerciciosDeRutina(@PathVariable Integer rutinaId) {
        List<RutinaEjercicioDTO> detalles = service.listarEjerciciosDeRutina(rutinaId);

        if (detalles.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(detalles);
    }

    @DeleteMapping("/ejercicios/{detalleId}")
    public ResponseEntity<Void> eliminarEjercicioDeRutina(@PathVariable Integer detalleId) {
        boolean eliminado = service.eliminarEjercicioDeRutina(detalleId);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{rutinaId}/asignar")
    public ResponseEntity<AsignacionRutinaDTO> asignarRutina(
            @PathVariable Integer rutinaId,
            @Valid @RequestBody AsignacionRutinaCreateDTO dto
    ) {
        AsignacionRutinaDTO asignacion = service.asignarRutina(rutinaId, dto);
        return ResponseEntity.status(201).body(asignacion);
    }

    @GetMapping("/usuario/{usuarioId}/asignaciones")
    public ResponseEntity<List<AsignacionRutinaDTO>> buscarAsignacionesPorUsuario(@PathVariable Integer usuarioId) {
        List<AsignacionRutinaDTO> asignaciones = service.buscarAsignacionesPorUsuario(usuarioId);

        if (asignaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(asignaciones);
    }

    @GetMapping("/usuario/{usuarioId}/activas")
    public ResponseEntity<List<AsignacionRutinaDTO>> buscarAsignacionesActivasPorUsuario(@PathVariable Integer usuarioId) {
        List<AsignacionRutinaDTO> asignaciones = service.buscarAsignacionesActivasPorUsuario(usuarioId);

        if (asignaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(asignaciones);
    }

    @PutMapping("/asignaciones/{id}/desactivar")
    public ResponseEntity<AsignacionRutinaDTO> desactivarAsignacion(@PathVariable Integer id) {
        Optional<AsignacionRutinaDTO> asignacion = service.desactivarAsignacion(id);

        if (asignacion.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(asignacion.get());
    }
}