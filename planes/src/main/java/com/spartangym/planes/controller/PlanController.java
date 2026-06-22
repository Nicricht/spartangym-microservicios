package com.spartangym.planes.controller;

import com.spartangym.planes.dto.PlanCreateDTO;
import com.spartangym.planes.dto.PlanDTO;
import com.spartangym.planes.service.PlanService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/planes")
public class PlanController {

    private final PlanService service;

    public PlanController(PlanService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<PlanDTO>> listar() {
        List<PlanDTO> planes = service.listarPlanes();

        if (planes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(planes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlanDTO> buscarPorId(@PathVariable Integer id) {
        Optional<PlanDTO> plan = service.buscarPlanPorId(id);

        if (plan.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(plan.get());
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<PlanDTO>> buscarPorEstado(@PathVariable String estado) {
        List<PlanDTO> planes = service.buscarPlanesPorEstado(estado);

        if (planes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(planes);
    }

    @PostMapping
    public ResponseEntity<PlanDTO> crear(@Valid @RequestBody PlanCreateDTO dto) {
        PlanDTO nuevo = service.crearPlan(dto);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlanDTO> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody PlanCreateDTO dto
    ) {
        Optional<PlanDTO> plan = service.actualizarPlan(id, dto);

        if (plan.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(plan.get());
    }

    @PutMapping("/{id}/activar")
    public ResponseEntity<PlanDTO> activar(@PathVariable Integer id) {
        Optional<PlanDTO> plan = service.activarPlan(id);

        if (plan.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(plan.get());
    }

    @PutMapping("/{id}/desactivar")
    public ResponseEntity<PlanDTO> desactivar(@PathVariable Integer id) {
        Optional<PlanDTO> plan = service.desactivarPlan(id);

        if (plan.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(plan.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminarPlan(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}