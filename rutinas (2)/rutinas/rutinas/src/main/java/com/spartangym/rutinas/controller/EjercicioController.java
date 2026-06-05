package com.spartangym.rutinas.controller;

import com.spartangym.rutinas.dto.EjercicioCreateDTO;
import com.spartangym.rutinas.dto.EjercicioDTO;
import com.spartangym.rutinas.service.RutinaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/ejercicios")
public class EjercicioController {

    private final RutinaService service;

    public EjercicioController(RutinaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<EjercicioDTO>> listar() {
        List<EjercicioDTO> ejercicios = service.listarEjercicios();

        if (ejercicios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(ejercicios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EjercicioDTO> buscarPorId(@PathVariable Integer id) {
        Optional<EjercicioDTO> ejercicio = service.buscarEjercicioPorId(id);

        if (ejercicio.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ejercicio.get());
    }

    @GetMapping("/grupo-muscular/{grupoMuscular}")
    public ResponseEntity<List<EjercicioDTO>> buscarPorGrupoMuscular(@PathVariable String grupoMuscular) {
        List<EjercicioDTO> ejercicios = service.buscarEjerciciosPorGrupoMuscular(grupoMuscular);

        if (ejercicios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(ejercicios);
    }

    @PostMapping
    public ResponseEntity<EjercicioDTO> crear(@Valid @RequestBody EjercicioCreateDTO dto) {
        EjercicioDTO nuevo = service.crearEjercicio(dto);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EjercicioDTO> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody EjercicioCreateDTO dto
    ) {
        Optional<EjercicioDTO> ejercicio = service.actualizarEjercicio(id, dto);

        if (ejercicio.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ejercicio.get());
    }

    @PutMapping("/{id}/activar")
    public ResponseEntity<EjercicioDTO> activar(@PathVariable Integer id) {
        Optional<EjercicioDTO> ejercicio = service.activarEjercicio(id);

        if (ejercicio.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ejercicio.get());
    }

    @PutMapping("/{id}/desactivar")
    public ResponseEntity<EjercicioDTO> desactivar(@PathVariable Integer id) {
        Optional<EjercicioDTO> ejercicio = service.desactivarEjercicio(id);

        if (ejercicio.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ejercicio.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminarEjercicio(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}