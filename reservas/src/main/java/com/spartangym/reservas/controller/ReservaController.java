package com.spartangym.reservas.controller;

import com.spartangym.reservas.dto.ReservaCreateDTO;
import com.spartangym.reservas.dto.ReservaDTO;
import com.spartangym.reservas.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/reservas")
public class ReservaController {

    private final ReservaService service;

    public ReservaController(ReservaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ReservaDTO>> listar() {
        List<ReservaDTO> reservas = service.listar();

        if (reservas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(reservas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<ReservaDTO> reserva = service.buscarPorId(id);

        if (reserva.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(reserva.get());
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<ReservaDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<ReservaDTO> reservas = service.buscarPorUsuario(usuarioId);

        if (reservas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(reservas);
    }

    @GetMapping("/clase/{claseId}")
    public ResponseEntity<List<ReservaDTO>> buscarPorClase(@PathVariable Integer claseId) {
        List<ReservaDTO> reservas = service.buscarPorClase(claseId);

        if (reservas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(reservas);
    }

    @PostMapping
    public ResponseEntity<ReservaDTO> crear(@Valid @RequestBody ReservaCreateDTO dto) {
        ReservaDTO nueva = service.crear(dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}/cancelar")
    public ResponseEntity<ReservaDTO> cancelar(@PathVariable Integer id) {
        Optional<ReservaDTO> reserva = service.cancelar(id);

        if (reserva.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(reserva.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminar(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}