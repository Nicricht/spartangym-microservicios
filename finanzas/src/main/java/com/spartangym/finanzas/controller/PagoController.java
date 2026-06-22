package com.spartangym.finanzas.controller;

import com.spartangym.finanzas.dto.PagoCreateDTO;
import com.spartangym.finanzas.dto.PagoDTO;
import com.spartangym.finanzas.service.FinanzasService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/pagos")
public class PagoController {

    private final FinanzasService service;

    public PagoController(FinanzasService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<PagoDTO>> listar() {
        List<PagoDTO> pagos = service.listarPagos();

        if (pagos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(pagos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PagoDTO> buscarPorId(@PathVariable Integer id) {
        Optional<PagoDTO> pago = service.buscarPagoPorId(id);

        if (pago.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(pago.get());
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<PagoDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<PagoDTO> pagos = service.buscarPagosPorUsuario(usuarioId);

        if (pagos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(pagos);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<PagoDTO>> buscarPorEstado(@PathVariable String estado) {
        List<PagoDTO> pagos = service.buscarPagosPorEstado(estado);

        if (pagos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(pagos);
    }

    @PostMapping
    public ResponseEntity<PagoDTO> registrar(@Valid @RequestBody PagoCreateDTO dto) {
        PagoDTO pago = service.registrarPago(dto);
        return ResponseEntity.status(201).body(pago);
    }

    @PutMapping("/{id}/anular")
    public ResponseEntity<PagoDTO> anular(@PathVariable Integer id) {
        Optional<PagoDTO> pago = service.anularPago(id);

        if (pago.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(pago.get());
    }
}