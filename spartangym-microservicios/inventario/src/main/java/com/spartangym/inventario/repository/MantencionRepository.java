package com.spartangym.inventario.repository;

import com.spartangym.inventario.model.Mantencion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MantencionRepository extends JpaRepository<Mantencion, Integer> {

    List<Mantencion> findByEquipo_Id(Integer equipoId);

    List<Mantencion> findByEstadoIgnoreCase(String estado);
}
