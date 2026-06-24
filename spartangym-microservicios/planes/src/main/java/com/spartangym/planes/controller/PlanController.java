package com.spartangym.planes.controller;

import com.spartangym.planes.dto.PlanCreateDTO;
import com.spartangym.planes.dto.PlanDTO;
import com.spartangym.planes.service.PlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Planes", description = "Endpoints para gestionar planes del gimnasio")
@RestController
@RequestMapping("/api/v1/planes")
public class PlanController {

    private final PlanService service;

    public PlanController(PlanService service) {
        this.service = service;
    }

    @Operation(summary = "Listar planes", description = "Obtiene todos los planes registrados en el sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Planes encontrados correctamente"),
            @ApiResponse(responseCode = "204", description = "No existen planes registrados")
    })
    @GetMapping
    public ResponseEntity<List<PlanDTO>> listar() {
        List<PlanDTO> planes = service.listarPlanes();
        if (planes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(planes);
    }

    @Operation(summary = "Buscar plan por ID", description = "Busca un plan especifico mediante su identificador")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Plan encontrado"),
            @ApiResponse(responseCode = "404", description = "Plan no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<PlanDTO> buscarPorId(@PathVariable Integer id) {
        Optional<PlanDTO> plan = service.buscarPlanPorId(id);
        if (plan.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(plan.get());
    }

    @Operation(summary = "Buscar planes por estado", description = "Filtra planes por estado, por ejemplo ACTIVO o INACTIVO")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Planes encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen planes con ese estado")
    })
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<PlanDTO>> buscarPorEstado(@PathVariable String estado) {
        List<PlanDTO> planes = service.buscarPlanesPorEstado(estado);
        if (planes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(planes);
    }

    @Operation(summary = "Crear plan", description = "Registra un nuevo plan de membresia para el gimnasio")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Plan creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos")
    })
    @PostMapping
    public ResponseEntity<PlanDTO> crear(@Valid @RequestBody PlanCreateDTO dto) {
        PlanDTO nuevo = service.crearPlan(dto);
        return ResponseEntity.status(201).body(nuevo);
    }

    @Operation(summary = "Actualizar plan", description = "Actualiza los datos de un plan existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Plan actualizado"),
            @ApiResponse(responseCode = "404", description = "Plan no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<PlanDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody PlanCreateDTO dto) {
        Optional<PlanDTO> plan = service.actualizarPlan(id, dto);
        if (plan.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(plan.get());
    }

    @Operation(summary = "Activar plan", description = "Cambia el estado del plan a ACTIVO")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Plan activado"),
            @ApiResponse(responseCode = "404", description = "Plan no encontrado")
    })
    @PutMapping("/{id}/activar")
    public ResponseEntity<PlanDTO> activar(@PathVariable Integer id) {
        Optional<PlanDTO> plan = service.activarPlan(id);
        if (plan.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(plan.get());
    }

    @Operation(summary = "Desactivar plan", description = "Cambia el estado del plan a INACTIVO")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Plan desactivado"),
            @ApiResponse(responseCode = "404", description = "Plan no encontrado")
    })
    @PutMapping("/{id}/desactivar")
    public ResponseEntity<PlanDTO> desactivar(@PathVariable Integer id) {
        Optional<PlanDTO> plan = service.desactivarPlan(id);
        if (plan.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(plan.get());
    }

    @Operation(summary = "Eliminar plan", description = "Elimina un plan por su identificador")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Plan eliminado"),
            @ApiResponse(responseCode = "404", description = "Plan no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminarPlan(id);
        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
