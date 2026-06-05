package com.spartangym.inventario.controller;

import com.spartangym.inventario.dto.ProductoCreateDTO;
import com.spartangym.inventario.dto.ProductoDTO;
import com.spartangym.inventario.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> listar() {
        List<ProductoDTO> productos = service.listar();

        if (productos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> buscarPorId(@PathVariable Integer id) {
        Optional<ProductoDTO> producto = service.buscarPorId(id);

        if (producto.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(producto.get());
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ProductoDTO>> buscarPorCategoria(
            @PathVariable String categoria
    ) {
        List<ProductoDTO> productos = service.buscarPorCategoria(categoria);

        if (productos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(productos);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ProductoDTO>> buscarPorEstado(
            @PathVariable String estado
    ) {
        List<ProductoDTO> productos = service.buscarPorEstado(estado);

        if (productos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(productos);
    }

    @GetMapping("/stock-bajo")
    public ResponseEntity<List<ProductoDTO>> buscarStockBajo() {
        List<ProductoDTO> productos = service.buscarStockBajo();

        if (productos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(productos);
    }

    @PostMapping
    public ResponseEntity<ProductoDTO> crear(
            @Valid @RequestBody ProductoCreateDTO dto
    ) {
        ProductoDTO nuevo = service.crear(dto);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody ProductoCreateDTO dto
    ) {
        Optional<ProductoDTO> producto = service.actualizar(id, dto);

        if (producto.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(producto.get());
    }

    @PutMapping("/{id}/activar")
    public ResponseEntity<ProductoDTO> activar(@PathVariable Integer id) {
        Optional<ProductoDTO> producto = service.activar(id);

        if (producto.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(producto.get());
    }

    @PutMapping("/{id}/desactivar")
    public ResponseEntity<ProductoDTO> desactivar(@PathVariable Integer id) {
        Optional<ProductoDTO> producto = service.desactivar(id);

        if (producto.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(producto.get());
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