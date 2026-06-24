package com.spartangym.inventario.repository;

import com.spartangym.inventario.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    List<Producto> findByCategoriaIgnoreCase(String categoria);

    List<Producto> findByEstadoIgnoreCase(String estado);

    List<Producto> findByStockActualLessThanEqual(Integer stockMinimo);
}
