package com.spartangym.finanzas.controller;

import com.spartangym.finanzas.dto.DeudaCreateDTO;
import com.spartangym.finanzas.dto.DeudaDTO;
import com.spartangym.finanzas.service.FinanzasService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/deudas")
public class DeudaController {

    private final FinanzasService service;

    public DeudaController(FinanzasService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<DeudaDTO>> listar() {
        List<DeudaDTO> deudas = service.listarDeudas();

        if (deudas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(deudas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeudaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<DeudaDTO> deuda = service.buscarDeudaPorId(id);

        if (deuda.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(deuda.get());
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<DeudaDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<DeudaDTO> deudas = service.buscarDeudasPorUsuario(usuarioId);

        if (deudas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(deudas);
    }

    @GetMapping("/usuario/{usuarioId}/pendientes")
    public ResponseEntity<List<DeudaDTO>> buscarPendientesPorUsuario(@PathVariable Integer usuarioId) {
        List<DeudaDTO> deudas = service.buscarDeudasPendientesPorUsuario(usuarioId);

        if (deudas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(deudas);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<DeudaDTO>> buscarPorEstado(@PathVariable String estado) {
        List<DeudaDTO> deudas = service.buscarDeudasPorEstado(estado);

        if (deudas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(deudas);
    }

    @PostMapping
    public ResponseEntity<DeudaDTO> crear(@Valid @RequestBody DeudaCreateDTO dto) {
        DeudaDTO deuda = service.crearDeuda(dto);
        return ResponseEntity.status(201).body(deuda);
    }

    @PutMapping("/{id}/pagar")
    public ResponseEntity<DeudaDTO> pagar(@PathVariable Integer id) {
        Optional<DeudaDTO> deuda = service.pagarDeuda(id);

        if (deuda.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(deuda.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminada = service.eliminarDeuda(id);

        if (!eliminada) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}