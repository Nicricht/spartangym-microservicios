package com.spartangym.asistencia.controller;

import com.spartangym.asistencia.dto.AsistenciaCreateDTO;
import com.spartangym.asistencia.dto.AsistenciaDTO;
import com.spartangym.asistencia.service.AsistenciaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/asistencias")
public class AsistenciaController {

    private final AsistenciaService service;

    public AsistenciaController(AsistenciaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<AsistenciaDTO>> listar() {
        List<AsistenciaDTO> asistencias = service.listar();

        if (asistencias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(asistencias);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AsistenciaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<AsistenciaDTO> asistencia = service.buscarPorId(id);

        if (asistencia.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(asistencia.get());
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<AsistenciaDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<AsistenciaDTO> asistencias = service.buscarPorUsuario(usuarioId);

        if (asistencias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(asistencias);
    }

    @GetMapping("/fecha/{fecha}")
    public ResponseEntity<List<AsistenciaDTO>> buscarPorFecha(@PathVariable LocalDate fecha) {
        List<AsistenciaDTO> asistencias = service.buscarPorFecha(fecha);

        if (asistencias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(asistencias);
    }

    @PostMapping("/check-in")
    public ResponseEntity<AsistenciaDTO> checkIn(@Valid @RequestBody AsistenciaCreateDTO dto) {
        AsistenciaDTO asistencia = service.checkIn(dto);
        return ResponseEntity.status(201).body(asistencia);
    }

    @PutMapping("/{id}/check-out")
    public ResponseEntity<AsistenciaDTO> checkOut(@PathVariable Integer id) {
        Optional<AsistenciaDTO> asistencia = service.checkOut(id);

        if (asistencia.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(asistencia.get());
    }
}