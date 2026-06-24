package com.spartangym.inventario.controller;

import com.spartangym.inventario.dto.EquipoCreateDTO;
import com.spartangym.inventario.dto.EquipoDTO;
import com.spartangym.inventario.dto.MantencionCreateDTO;
import com.spartangym.inventario.dto.MantencionDTO;
import com.spartangym.inventario.service.EquipoService;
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
@RequestMapping("/api/v1/equipos")
@Tag(name = "Equipos", description = "Gestion de equipos y mantenciones")
public class EquipoController {

    private final EquipoService service;

    public EquipoController(EquipoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar equipos", description = "Obtiene todos los equipos registrados.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Equipos encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen equipos registrados")
    })
    public ResponseEntity<List<EquipoDTO>> listar() {
        List<EquipoDTO> equipos = service.listarEquipos();

        if (equipos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(equipos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar equipo por ID", description = "Obtiene un equipo por su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Equipo encontrado"),
            @ApiResponse(responseCode = "404", description = "Equipo no encontrado")
    })
    public ResponseEntity<EquipoDTO> buscarPorId(@PathVariable Integer id) {
        Optional<EquipoDTO> equipo = service.buscarEquipoPorId(id);

        if (equipo.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(equipo.get());
    }

    @GetMapping("/zona/{zona}")
    @Operation(summary = "Buscar equipos por zona", description = "Filtra equipos por zona del gimnasio.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Equipos encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen equipos para la zona")
    })
    public ResponseEntity<List<EquipoDTO>> buscarPorZona(@PathVariable String zona) {
        List<EquipoDTO> equipos = service.buscarPorZona(zona);

        if (equipos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(equipos);
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Buscar equipos por estado", description = "Filtra equipos por estado operativo.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Equipos encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen equipos con ese estado")
    })
    public ResponseEntity<List<EquipoDTO>> buscarPorEstado(@PathVariable String estado) {
        List<EquipoDTO> equipos = service.buscarPorEstado(estado);

        if (equipos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(equipos);
    }

    @PostMapping
    @Operation(summary = "Crear equipo", description = "Registra un nuevo equipo.")
    @ApiResponse(responseCode = "201", description = "Equipo creado correctamente")
    public ResponseEntity<EquipoDTO> crear(@Valid @RequestBody EquipoCreateDTO dto) {
        EquipoDTO nuevo = service.crearEquipo(dto);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar equipo", description = "Actualiza los datos de un equipo.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Equipo actualizado"),
            @ApiResponse(responseCode = "404", description = "Equipo no encontrado")
    })
    public ResponseEntity<EquipoDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody EquipoCreateDTO dto) {
        Optional<EquipoDTO> equipo = service.actualizarEquipo(id, dto);

        if (equipo.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(equipo.get());
    }

    @PutMapping("/{id}/estado/{estado}")
    @Operation(summary = "Cambiar estado de equipo", description = "Actualiza el estado operativo de un equipo.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Estado actualizado"),
            @ApiResponse(responseCode = "404", description = "Equipo no encontrado")
    })
    public ResponseEntity<EquipoDTO> cambiarEstado(@PathVariable Integer id, @PathVariable String estado) {
        Optional<EquipoDTO> equipo = service.cambiarEstadoEquipo(id, estado);

        if (equipo.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(equipo.get());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar equipo", description = "Elimina un equipo por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Equipo eliminado"),
            @ApiResponse(responseCode = "404", description = "Equipo no encontrado")
    })
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminarEquipo(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/mantenciones")
    @Operation(summary = "Crear mantencion", description = "Registra una mantencion asociada a un equipo.")
    @ApiResponse(responseCode = "201", description = "Mantencion creada correctamente")
    public ResponseEntity<MantencionDTO> crearMantencion(@PathVariable Integer id, @Valid @RequestBody MantencionCreateDTO dto) {
        MantencionDTO nueva = service.crearMantencion(id, dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @GetMapping("/{id}/mantenciones")
    @Operation(summary = "Listar mantenciones por equipo", description = "Obtiene mantenciones asociadas a un equipo.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Mantenciones encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen mantenciones para el equipo")
    })
    public ResponseEntity<List<MantencionDTO>> listarMantencionesPorEquipo(@PathVariable Integer id) {
        List<MantencionDTO> mantenciones = service.listarMantencionesPorEquipo(id);

        if (mantenciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(mantenciones);
    }

    @GetMapping("/mantenciones/estado/{estado}")
    @Operation(summary = "Listar mantenciones por estado", description = "Filtra mantenciones por estado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Mantenciones encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen mantenciones con ese estado")
    })
    public ResponseEntity<List<MantencionDTO>> listarMantencionesPorEstado(@PathVariable String estado) {
        List<MantencionDTO> mantenciones = service.listarMantencionesPorEstado(estado);

        if (mantenciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(mantenciones);
    }
}
