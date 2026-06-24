package com.spartangym.clase.controller;

import com.spartangym.clase.dto.ClaseCreateDTO;
import com.spartangym.clase.dto.ClaseDTO;
import com.spartangym.clase.dto.DisponibilidadClaseDTO;
import com.spartangym.clase.dto.HorarioClaseCreateDTO;
import com.spartangym.clase.dto.HorarioClaseDTO;
import com.spartangym.clase.service.ClaseService;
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

@RestController
@RequestMapping("/api/v1/clases")
@Tag(name = "Clases", description = "Gestion de clases, cupos, horarios y disponibilidad")
public class ClaseController {

    private final ClaseService service;

    public ClaseController(ClaseService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar clases", description = "Obtiene todas las clases registradas.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Clases encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen clases registradas")
    })
    public ResponseEntity<List<ClaseDTO>> listar() {
        List<ClaseDTO> clases = service.listarClases();

        if (clases.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(clases);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar clase por ID", description = "Obtiene una clase especifica segun su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Clase encontrada"),
            @ApiResponse(responseCode = "404", description = "Clase no encontrada")
    })
    public ResponseEntity<ClaseDTO> buscarPorId(@PathVariable Integer id) {
        Optional<ClaseDTO> clase = service.buscarClasePorId(id);

        if (clase.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(clase.get());
    }

    @GetMapping("/categoria/{categoria}")
    @Operation(summary = "Buscar clases por categoria", description = "Filtra las clases por categoria.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Clases encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen clases para la categoria")
    })
    public ResponseEntity<List<ClaseDTO>> buscarPorCategoria(@PathVariable String categoria) {
        List<ClaseDTO> clases = service.buscarPorCategoria(categoria);

        if (clases.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(clases);
    }

    @GetMapping("/instructor/{instructorId}")
    @Operation(summary = "Buscar clases por instructor", description = "Lista clases asociadas a un instructor.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Clases encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen clases para el instructor")
    })
    public ResponseEntity<List<ClaseDTO>> buscarPorInstructor(@PathVariable Integer instructorId) {
        List<ClaseDTO> clases = service.buscarPorInstructor(instructorId);

        if (clases.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(clases);
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Buscar clases por estado", description = "Filtra clases por estado, por ejemplo ACTIVA o INACTIVA.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Clases encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen clases con ese estado")
    })
    public ResponseEntity<List<ClaseDTO>> buscarPorEstado(@PathVariable String estado) {
        List<ClaseDTO> clases = service.buscarPorEstado(estado);

        if (clases.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(clases);
    }

    @GetMapping("/{id}/disponibilidad")
    @Operation(summary = "Consultar disponibilidad", description = "Consulta cupos disponibles de una clase.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Disponibilidad encontrada"),
            @ApiResponse(responseCode = "404", description = "Clase no encontrada")
    })
    public ResponseEntity<DisponibilidadClaseDTO> disponibilidad(@PathVariable Integer id) {
        Optional<DisponibilidadClaseDTO> disponibilidad = service.obtenerDisponibilidad(id);

        if (disponibilidad.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(disponibilidad.get());
    }

    @PostMapping
    @Operation(summary = "Crear clase", description = "Registra una nueva clase en el sistema.")
    @ApiResponse(responseCode = "201", description = "Clase creada correctamente")
    public ResponseEntity<ClaseDTO> crear(@Valid @RequestBody ClaseCreateDTO dto) {
        ClaseDTO nueva = service.crearClase(dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar clase", description = "Actualiza los datos de una clase existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Clase actualizada"),
            @ApiResponse(responseCode = "404", description = "Clase no encontrada")
    })
    public ResponseEntity<ClaseDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody ClaseCreateDTO dto) {
        Optional<ClaseDTO> clase = service.actualizarClase(id, dto);

        if (clase.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(clase.get());
    }

    @PutMapping("/{id}/activar")
    @Operation(summary = "Activar clase", description = "Cambia una clase al estado activo.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Clase activada"),
            @ApiResponse(responseCode = "404", description = "Clase no encontrada")
    })
    public ResponseEntity<ClaseDTO> activar(@PathVariable Integer id) {
        Optional<ClaseDTO> clase = service.activarClase(id);

        if (clase.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(clase.get());
    }

    @PutMapping("/{id}/desactivar")
    @Operation(summary = "Desactivar clase", description = "Cambia una clase al estado inactivo.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Clase desactivada"),
            @ApiResponse(responseCode = "404", description = "Clase no encontrada")
    })
    public ResponseEntity<ClaseDTO> desactivar(@PathVariable Integer id) {
        Optional<ClaseDTO> clase = service.desactivarClase(id);

        if (clase.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(clase.get());
    }

    @PutMapping("/{id}/descontar-cupo")
    @Operation(summary = "Descontar cupo", description = "Descuenta un cupo disponible de la clase.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cupo descontado"),
            @ApiResponse(responseCode = "404", description = "Clase no encontrada")
    })
    public ResponseEntity<ClaseDTO> descontarCupo(@PathVariable Integer id) {
        Optional<ClaseDTO> clase = service.descontarCupo(id);

        if (clase.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(clase.get());
    }

    @PutMapping("/{id}/liberar-cupo")
    @Operation(summary = "Liberar cupo", description = "Devuelve un cupo disponible a la clase.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cupo liberado"),
            @ApiResponse(responseCode = "404", description = "Clase no encontrada")
    })
    public ResponseEntity<ClaseDTO> liberarCupo(@PathVariable Integer id) {
        Optional<ClaseDTO> clase = service.liberarCupo(id);

        if (clase.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(clase.get());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar clase", description = "Elimina una clase por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Clase eliminada"),
            @ApiResponse(responseCode = "404", description = "Clase no encontrada")
    })
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminarClase(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/horarios")
    @Operation(summary = "Crear horario", description = "Registra un horario para una clase.")
    @ApiResponse(responseCode = "201", description = "Horario creado correctamente")
    public ResponseEntity<HorarioClaseDTO> crearHorario(@PathVariable Integer id, @Valid @RequestBody HorarioClaseCreateDTO dto) {
        HorarioClaseDTO nuevo = service.crearHorario(id, dto);
        return ResponseEntity.status(201).body(nuevo);
    }

    @GetMapping("/{id}/horarios")
    @Operation(summary = "Listar horarios por clase", description = "Obtiene los horarios asociados a una clase.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Horarios encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen horarios para la clase")
    })
    public ResponseEntity<List<HorarioClaseDTO>> listarHorarios(@PathVariable Integer id) {
        List<HorarioClaseDTO> horarios = service.listarHorariosPorClase(id);

        if (horarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(horarios);
    }

    @GetMapping("/horarios/fecha/{fecha}")
    @Operation(summary = "Listar horarios por fecha", description = "Obtiene horarios de clases para una fecha determinada.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Horarios encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen horarios para la fecha")
    })
    public ResponseEntity<List<HorarioClaseDTO>> listarHorariosPorFecha(@PathVariable LocalDate fecha) {
        List<HorarioClaseDTO> horarios = service.listarHorariosPorFecha(fecha);

        if (horarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(horarios);
    }
}
