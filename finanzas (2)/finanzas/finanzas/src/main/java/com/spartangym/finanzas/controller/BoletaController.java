package com.spartangym.finanzas.controller;

import com.spartangym.finanzas.dto.BoletaDTO;
import com.spartangym.finanzas.service.FinanzasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/boletas")
public class BoletaController {

    private final FinanzasService service;

    public BoletaController(FinanzasService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<BoletaDTO>> listar() {
        List<BoletaDTO> boletas = service.listarBoletas();

        if (boletas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(boletas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BoletaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<BoletaDTO> boleta = service.buscarBoletaPorId(id);

        if (boleta.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(boleta.get());
    }

    @GetMapping("/pago/{pagoId}")
    public ResponseEntity<BoletaDTO> buscarPorPago(@PathVariable Integer pagoId) {
        Optional<BoletaDTO> boleta = service.buscarBoletaPorPago(pagoId);

        if (boleta.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(boleta.get());
    }
}