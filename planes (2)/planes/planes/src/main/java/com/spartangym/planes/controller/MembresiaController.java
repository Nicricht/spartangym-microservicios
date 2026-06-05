package com.spartangym.planes.controller;

import com.spartangym.planes.dto.MembresiaCreateDTO;
import com.spartangym.planes.dto.MembresiaDTO;
import com.spartangym.planes.dto.MembresiaVigenteDTO;
import com.spartangym.planes.service.PlanService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/membresias")
public class MembresiaController {

    private final PlanService service;

    public MembresiaController(PlanService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<MembresiaDTO>> listar() {
        List<MembresiaDTO> membresias = service.listarMembresias();

        if (membresias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(membresias);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembresiaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<MembresiaDTO> membresia = service.buscarMembresiaPorId(id);

        if (membresia.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(membresia.get());
    }

    @PostMapping
    public ResponseEntity<MembresiaDTO> crear(@Valid @RequestBody MembresiaCreateDTO dto) {
        MembresiaDTO nueva = service.crearMembresia(dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<MembresiaDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<MembresiaDTO> membresias = service.buscarMembresiasPorUsuario(usuarioId);

        if (membresias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(membresias);
    }

    @GetMapping("/plan/{planId}")
    public ResponseEntity<List<MembresiaDTO>> buscarPorPlan(@PathVariable Integer planId) {
        List<MembresiaDTO> membresias = service.buscarMembresiasPorPlan(planId);

        if (membresias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(membresias);
    }

    @GetMapping("/usuario/{usuarioId}/vigente")
    public ResponseEntity<MembresiaVigenteDTO> buscarVigente(@PathVariable Integer usuarioId) {
        MembresiaVigenteDTO membresia = service.buscarMembresiaVigente(usuarioId);
        return ResponseEntity.ok(membresia);
    }

    @PutMapping("/{id}/activar")
    public ResponseEntity<MembresiaDTO> activar(@PathVariable Integer id) {
        Optional<MembresiaDTO> membresia = service.activarMembresia(id);

        if (membresia.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(membresia.get());
    }

    @PutMapping("/{id}/desactivar")
    public ResponseEntity<MembresiaDTO> desactivar(@PathVariable Integer id) {
        Optional<MembresiaDTO> membresia = service.desactivarMembresia(id);

        if (membresia.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(membresia.get());
    }
}