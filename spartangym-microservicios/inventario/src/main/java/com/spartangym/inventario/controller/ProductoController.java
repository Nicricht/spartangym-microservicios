package com.spartangym.inventario.controller;

import com.spartangym.inventario.dto.ProductoCreateDTO;
import com.spartangym.inventario.dto.ProductoDTO;
import com.spartangym.inventario.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/productos")
@Tag(name = "Productos", description = "Gestion de productos del inventario")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar productos", description = "Obtiene todos los productos registrados.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Productos encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen productos registrados")
    })
    public ResponseEntity<List<ProductoDTO>> listar() {
        List<ProductoDTO> productos = service.listar();

        if (productos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar producto por ID", description = "Obtiene un producto especifico por su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto encontrado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<ProductoDTO> buscarPorId(@PathVariable Integer id) {
        Optional<ProductoDTO> producto = service.buscarPorId(id);

        if (producto.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(producto.get());
    }

    @GetMapping("/categoria/{categoria}")
    @Operation(summary = "Buscar productos por categoria", description = "Filtra productos por categoria.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Productos encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen productos para la categoria")
    })
    public ResponseEntity<List<ProductoDTO>> buscarPorCategoria(@PathVariable String categoria) {
        List<ProductoDTO> productos = service.buscarPorCategoria(categoria);

        if (productos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(productos);
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Buscar productos por estado", description = "Filtra productos por estado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Productos encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen productos con ese estado")
    })
    public ResponseEntity<List<ProductoDTO>> buscarPorEstado(@PathVariable String estado) {
        List<ProductoDTO> productos = service.buscarPorEstado(estado);

        if (productos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(productos);
    }

    @GetMapping("/stock-bajo")
    @Operation(summary = "Buscar productos con stock bajo", description = "Obtiene productos que requieren reposicion.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Productos con stock bajo encontrados"),
            @ApiResponse(responseCode = "204", description = "No existen productos con stock bajo")
    })
    public ResponseEntity<List<ProductoDTO>> buscarStockBajo() {
        List<ProductoDTO> productos = service.buscarStockBajo();

        if (productos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(productos);
    }

    @PostMapping
    @Operation(summary = "Crear producto", description = "Registra un nuevo producto en inventario.")
    @ApiResponse(responseCode = "201", description = "Producto creado correctamente")
    public ResponseEntity<ProductoDTO> crear(@Valid @RequestBody ProductoCreateDTO dto) {
        ProductoDTO nuevo = service.crear(dto);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto", description = "Actualiza los datos de un producto existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto actualizado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<ProductoDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody ProductoCreateDTO dto) {
        Optional<ProductoDTO> producto = service.actualizar(id, dto);

        if (producto.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(producto.get());
    }

    @PutMapping("/{id}/activar")
    @Operation(summary = "Activar producto", description = "Cambia el producto al estado activo.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto activado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<ProductoDTO> activar(@PathVariable Integer id) {
        Optional<ProductoDTO> producto = service.activar(id);

        if (producto.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(producto.get());
    }

    @PutMapping("/{id}/desactivar")
    @Operation(summary = "Desactivar producto", description = "Cambia el producto al estado inactivo.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto desactivado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<ProductoDTO> desactivar(@PathVariable Integer id) {
        Optional<ProductoDTO> producto = service.desactivar(id);

        if (producto.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(producto.get());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto", description = "Elimina un producto por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Producto eliminado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminar(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
