package com.spartangym.inventario.service;

import com.spartangym.inventario.dto.ProductoCreateDTO;
import com.spartangym.inventario.dto.ProductoDTO;
import com.spartangym.inventario.model.Producto;
import com.spartangym.inventario.repository.ProductoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private static final Logger log = LoggerFactory.getLogger(ProductoService.class);

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<ProductoDTO> listar() {
        return convertirLista(repository.findAll());
    }

    public Optional<ProductoDTO> buscarPorId(Integer id) {
        return repository.findById(id).map(this::convertirADTO);
    }

    public List<ProductoDTO> buscarPorCategoria(String categoria) {
        return convertirLista(repository.findByCategoriaIgnoreCase(categoria));
    }

    public List<ProductoDTO> buscarPorEstado(String estado) {
        return convertirLista(repository.findByEstadoIgnoreCase(estado));
    }

    public List<ProductoDTO> buscarStockBajo() {
        List<Producto> productos = repository.findAll();
        List<Producto> stockBajo = new ArrayList<>();

        for (Producto producto : productos) {
            if (producto.getStockActual() <= producto.getStockMinimo()) {
                stockBajo.add(producto);
            }
        }

        return convertirLista(stockBajo);
    }

    public ProductoDTO crear(ProductoCreateDTO dto) {
        Producto producto = new Producto();
        aplicarDatos(producto, dto);
        producto.setEstado("ACTIVO");

        Producto guardado = repository.save(producto);
        log.info("PRODUCTO_CREATED productoId={} nombre={}", guardado.getId(), guardado.getNombre());
        return convertirADTO(guardado);
    }

    public Optional<ProductoDTO> actualizar(Integer id, ProductoCreateDTO dto) {
        Optional<Producto> productoOpt = repository.findById(id);

        if (productoOpt.isEmpty()) {
            return Optional.empty();
        }

        Producto producto = productoOpt.get();
        aplicarDatos(producto, dto);

        return Optional.of(convertirADTO(repository.save(producto)));
    }

    public Optional<ProductoDTO> activar(Integer id) {
        return cambiarEstado(id, "ACTIVO");
    }

    public Optional<ProductoDTO> desactivar(Integer id) {
        return cambiarEstado(id, "INACTIVO");
    }

    public boolean eliminar(Integer id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    private Optional<ProductoDTO> cambiarEstado(Integer id, String estado) {
        Optional<Producto> productoOpt = repository.findById(id);

        if (productoOpt.isEmpty()) {
            return Optional.empty();
        }

        Producto producto = productoOpt.get();
        producto.setEstado(estado);

        return Optional.of(convertirADTO(repository.save(producto)));
    }

    private void aplicarDatos(Producto producto, ProductoCreateDTO dto) {
        producto.setNombre(dto.getNombre());
        producto.setCategoria(dto.getCategoria());
        producto.setStockActual(dto.getStockActual());
        producto.setStockMinimo(dto.getStockMinimo());
        producto.setPrecioVenta(dto.getPrecioVenta());
    }

    private List<ProductoDTO> convertirLista(List<Producto> productos) {
        List<ProductoDTO> respuesta = new ArrayList<>();

        for (Producto producto : productos) {
            respuesta.add(convertirADTO(producto));
        }

        return respuesta;
    }

    private ProductoDTO convertirADTO(Producto producto) {
        return new ProductoDTO(
                producto.getId(),
                producto.getNombre(),
                producto.getCategoria(),
                producto.getStockActual(),
                producto.getStockMinimo(),
                producto.getPrecioVenta(),
                producto.getEstado()
        );
    }
}
