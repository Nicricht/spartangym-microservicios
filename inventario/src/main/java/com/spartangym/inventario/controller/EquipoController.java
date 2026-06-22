package com.spartangym.inventario.controller;

import com.spartangym.inventario.dto.EquipoCreateDTO;
import com.spartangym.inventario.dto.EquipoDTO;
import com.spartangym.inventario.dto.MantencionCreateDTO;
import com.spartangym.inventario.dto.MantencionDTO;
import com.spartangym.inventario.service.EquipoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/equipos")
public class EquipoController {

    private final EquipoService service;

    public EquipoController(EquipoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<EquipoDTO>> listar() {
        List<EquipoDTO> equipos = service.listarEquipos();

        if (equipos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(equipos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipoDTO> buscarPorId(@PathVariable Integer id) {
        Optional<EquipoDTO> equipo = service.buscarEquipoPorId(id);

        if (equipo.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(equipo.get());
    }

    @GetMapping("/zona/{zona}")
    public ResponseEntity<List<EquipoDTO>> buscarPorZona(
            @PathVariable String zona
    ) {
        List<EquipoDTO> equipos = service.buscarPorZona(zona);

        if (equipos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(equipos);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<EquipoDTO>> buscarPorEstado(
            @PathVariable String estado
    ) {
        List<EquipoDTO> equipos = service.buscarPorEstado(estado);

        if (equipos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(equipos);
    }

    @PostMapping
    public ResponseEntity<EquipoDTO> crear(
            @Valid @RequestBody EquipoCreateDTO dto
    ) {
        EquipoDTO nuevo = service.crearEquipo(dto);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipoDTO> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody EquipoCreateDTO dto
    ) {
        Optional<EquipoDTO> equipo = service.actualizarEquipo(id, dto);

        if (equipo.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(equipo.get());
    }

    @PutMapping("/{id}/estado/{estado}")
    public ResponseEntity<EquipoDTO> cambiarEstado(
            @PathVariable Integer id,
            @PathVariable String estado
    ) {
        Optional<EquipoDTO> equipo = service.cambiarEstadoEquipo(id, estado);

        if (equipo.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(equipo.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminarEquipo(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/mantenciones")
    public ResponseEntity<MantencionDTO> crearMantencion(
            @PathVariable Integer id,
            @Valid @RequestBody MantencionCreateDTO dto
    ) {
        MantencionDTO nueva = service.crearMantencion(id, dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @GetMapping("/{id}/mantenciones")
    public ResponseEntity<List<MantencionDTO>> listarMantencionesPorEquipo(
            @PathVariable Integer id
    ) {
        List<MantencionDTO> mantenciones = service.listarMantencionesPorEquipo(id);

        if (mantenciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(mantenciones);
    }

    @GetMapping("/mantenciones/estado/{estado}")
    public ResponseEntity<List<MantencionDTO>> listarMantencionesPorEstado(
            @PathVariable String estado
    ) {
        List<MantencionDTO> mantenciones = service.listarMantencionesPorEstado(estado);

        if (mantenciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(mantenciones);
    }
}