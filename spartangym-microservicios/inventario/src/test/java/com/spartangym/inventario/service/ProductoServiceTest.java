package com.spartangym.inventario.service;

import com.spartangym.inventario.dto.ProductoDTO;
import com.spartangym.inventario.dto.ProductoCreateDTO;
import com.spartangym.inventario.model.Producto;
import com.spartangym.inventario.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository repository;

    @InjectMocks
    private ProductoService service;

    @Test
    void buscarStockBajoDevuelveProductosConStockMenorOIgualAlMinimo() {
        Producto bajo = new Producto(1, "Guantes", "Accesorios", 2, 5, 12990.0, "ACTIVO");
        Producto justo = new Producto(2, "Toalla", "Accesorios", 3, 3, 6990.0, "ACTIVO");
        Producto suficiente = new Producto(3, "Botella", "Accesorios", 10, 4, 4990.0, "ACTIVO");

        when(repository.findAll()).thenReturn(List.of(bajo, justo, suficiente));

        List<ProductoDTO> resultado = service.buscarStockBajo();

        assertEquals(2, resultado.size());
        assertEquals("Guantes", resultado.get(0).getNombre());
        assertEquals("Toalla", resultado.get(1).getNombre());
    }

    @Test
    void crudYConsultasDeProductoFuncionan() {
        Producto producto = new Producto(1, "Guantes", "ACCESORIOS", 5, 2, 12990.0, "ACTIVO");
        when(repository.findAll()).thenReturn(List.of(producto));
        when(repository.findById(1)).thenReturn(Optional.of(producto));
        when(repository.findById(99)).thenReturn(Optional.empty());
        when(repository.findByCategoriaIgnoreCase("ACCESORIOS")).thenReturn(List.of(producto));
        when(repository.findByEstadoIgnoreCase("ACTIVO")).thenReturn(List.of(producto));
        when(repository.save(any(Producto.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(repository.existsById(1)).thenReturn(true);
        when(repository.existsById(99)).thenReturn(false);

        assertEquals(1, service.listar().size());
        assertTrue(service.buscarPorId(1).isPresent());
        assertTrue(service.buscarPorId(99).isEmpty());
        assertEquals(1, service.buscarPorCategoria("ACCESORIOS").size());
        assertEquals(1, service.buscarPorEstado("ACTIVO").size());
        assertEquals("Guantes", service.crear(dto()).getNombre());
        assertTrue(service.actualizar(1, dto()).isPresent());
        assertTrue(service.actualizar(99, dto()).isEmpty());
        assertEquals("INACTIVO", service.desactivar(1).orElseThrow().getEstado());
        assertEquals("ACTIVO", service.activar(1).orElseThrow().getEstado());
        assertTrue(service.eliminar(1));
        assertFalse(service.eliminar(99));
        verify(repository).deleteById(1);
    }

    private ProductoCreateDTO dto() {
        ProductoCreateDTO dto = new ProductoCreateDTO();
        dto.setNombre("Guantes");
        dto.setCategoria("ACCESORIOS");
        dto.setStockActual(5);
        dto.setStockMinimo(2);
        dto.setPrecioVenta(12990.0);
        return dto;
    }
}
