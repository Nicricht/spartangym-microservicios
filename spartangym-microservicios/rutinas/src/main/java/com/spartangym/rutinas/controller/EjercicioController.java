package com.spartangym.rutinas.controller;

import com.spartangym.rutinas.dto.EjercicioCreateDTO;
import com.spartangym.rutinas.dto.EjercicioDTO;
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
@RequestMapping("/api/v1/ejercicios")
@Tag(name = "Ejercicios", description = "Gestión del catálogo de ejercicios")
public class EjercicioController {

    private final RutinaService service;

    public EjercicioController(RutinaService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar ejercicios")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Ejercicios encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen ejercicios")
    })
    public ResponseEntity<List<EjercicioDTO>> listar() {
        List<EjercicioDTO> ejercicios = service.listarEjercicios();

        if (ejercicios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(ejercicios);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar ejercicio por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Ejercicio encontrado"),
            @ApiResponse(responseCode = "404", description = "Ejercicio no encontrado")
    })
    public ResponseEntity<EjercicioDTO> buscarPorId(@PathVariable Integer id) {
        Optional<EjercicioDTO> ejercicio = service.buscarEjercicioPorId(id);

        if (ejercicio.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ejercicio.get());
    }

    @GetMapping("/grupo-muscular/{grupoMuscular}")
    @Operation(summary = "Buscar ejercicios por grupo muscular")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Ejercicios encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen coincidencias")
    })
    public ResponseEntity<List<EjercicioDTO>> buscarPorGrupoMuscular(@PathVariable String grupoMuscular) {
        List<EjercicioDTO> ejercicios = service.buscarEjerciciosPorGrupoMuscular(grupoMuscular);

        if (ejercicios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(ejercicios);
    }

    @PostMapping
    @Operation(summary = "Crear ejercicio")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Ejercicio creado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    public ResponseEntity<EjercicioDTO> crear(@Valid @RequestBody EjercicioCreateDTO dto) {
        EjercicioDTO nuevo = service.crearEjercicio(dto);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar ejercicio")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Ejercicio actualizado"),
            @ApiResponse(responseCode = "404", description = "Ejercicio no encontrado")
    })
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
    @Operation(summary = "Activar ejercicio")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Ejercicio activado"),
            @ApiResponse(responseCode = "404", description = "Ejercicio no encontrado")
    })
    public ResponseEntity<EjercicioDTO> activar(@PathVariable Integer id) {
        Optional<EjercicioDTO> ejercicio = service.activarEjercicio(id);

        if (ejercicio.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ejercicio.get());
    }

    @PutMapping("/{id}/desactivar")
    @Operation(summary = "Desactivar ejercicio")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Ejercicio desactivado"),
            @ApiResponse(responseCode = "404", description = "Ejercicio no encontrado")
    })
    public ResponseEntity<EjercicioDTO> desactivar(@PathVariable Integer id) {
        Optional<EjercicioDTO> ejercicio = service.desactivarEjercicio(id);

        if (ejercicio.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ejercicio.get());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar ejercicio")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Ejercicio eliminado"),
            @ApiResponse(responseCode = "404", description = "Ejercicio no encontrado")
    })
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminarEjercicio(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
