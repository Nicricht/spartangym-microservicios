package com.spartangym.inventario.service;

import com.spartangym.inventario.dto.ProductoDTO;
import com.spartangym.inventario.model.Producto;
import com.spartangym.inventario.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
}
