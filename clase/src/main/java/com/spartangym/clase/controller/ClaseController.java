package com.spartangym.clase.controller;

import com.spartangym.clase.dto.ClaseCreateDTO;
import com.spartangym.clase.dto.ClaseDTO;
import com.spartangym.clase.dto.DisponibilidadClaseDTO;
import com.spartangym.clase.dto.HorarioClaseCreateDTO;
import com.spartangym.clase.dto.HorarioClaseDTO;
import com.spartangym.clase.service.ClaseService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/clases")
public class ClaseController {

    private final ClaseService service;

    public ClaseController(ClaseService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ClaseDTO>> listar() {
        List<ClaseDTO> clases = service.listarClases();

        if (clases.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(clases);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClaseDTO> buscarPorId(@PathVariable Integer id) {
        Optional<ClaseDTO> clase = service.buscarClasePorId(id);

        if (clase.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(clase.get());
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ClaseDTO>> buscarPorCategoria(@PathVariable String categoria) {
        List<ClaseDTO> clases = service.buscarPorCategoria(categoria);

        if (clases.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(clases);
    }

    @GetMapping("/instructor/{instructorId}")
    public ResponseEntity<List<ClaseDTO>> buscarPorInstructor(@PathVariable Integer instructorId) {
        List<ClaseDTO> clases = service.buscarPorInstructor(instructorId);

        if (clases.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(clases);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ClaseDTO>> buscarPorEstado(@PathVariable String estado) {
        List<ClaseDTO> clases = service.buscarPorEstado(estado);

        if (clases.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(clases);
    }

    @GetMapping("/{id}/disponibilidad")
    public ResponseEntity<DisponibilidadClaseDTO> disponibilidad(@PathVariable Integer id) {
        Optional<DisponibilidadClaseDTO> disponibilidad = service.obtenerDisponibilidad(id);

        if (disponibilidad.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(disponibilidad.get());
    }

    @PostMapping
    public ResponseEntity<ClaseDTO> crear(@Valid @RequestBody ClaseCreateDTO dto) {
        ClaseDTO nueva = service.crearClase(dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClaseDTO> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody ClaseCreateDTO dto
    ) {
        Optional<ClaseDTO> clase = service.actualizarClase(id, dto);

        if (clase.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(clase.get());
    }

    @PutMapping("/{id}/activar")
    public ResponseEntity<ClaseDTO> activar(@PathVariable Integer id) {
        Optional<ClaseDTO> clase = service.activarClase(id);

        if (clase.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(clase.get());
    }

    @PutMapping("/{id}/desactivar")
    public ResponseEntity<ClaseDTO> desactivar(@PathVariable Integer id) {
        Optional<ClaseDTO> clase = service.desactivarClase(id);

        if (clase.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(clase.get());
    }

    @PutMapping("/{id}/descontar-cupo")
    public ResponseEntity<ClaseDTO> descontarCupo(@PathVariable Integer id) {
        Optional<ClaseDTO> clase = service.descontarCupo(id);

        if (clase.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(clase.get());
    }

    @PutMapping("/{id}/liberar-cupo")
    public ResponseEntity<ClaseDTO> liberarCupo(@PathVariable Integer id) {
        Optional<ClaseDTO> clase = service.liberarCupo(id);

        if (clase.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(clase.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminarClase(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/horarios")
    public ResponseEntity<HorarioClaseDTO> crearHorario(
            @PathVariable Integer id,
            @Valid @RequestBody HorarioClaseCreateDTO dto
    ) {
        HorarioClaseDTO nuevo = service.crearHorario(id, dto);
        return ResponseEntity.status(201).body(nuevo);
    }

    @GetMapping("/{id}/horarios")
    public ResponseEntity<List<HorarioClaseDTO>> listarHorarios(@PathVariable Integer id) {
        List<HorarioClaseDTO> horarios = service.listarHorariosPorClase(id);

        if (horarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(horarios);
    }

    @GetMapping("/horarios/fecha/{fecha}")
    public ResponseEntity<List<HorarioClaseDTO>> listarHorariosPorFecha(@PathVariable LocalDate fecha) {
        List<HorarioClaseDTO> horarios = service.listarHorariosPorFecha(fecha);

        if (horarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(horarios);
    }
}