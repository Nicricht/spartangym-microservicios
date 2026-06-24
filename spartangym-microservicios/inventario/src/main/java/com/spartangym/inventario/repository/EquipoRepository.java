package com.spartangym.inventario.repository;

import com.spartangym.inventario.model.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EquipoRepository extends JpaRepository<Equipo, Integer> {

    List<Equipo> findByZonaIgnoreCase(String zona);

    List<Equipo> findByEstadoIgnoreCase(String estado);
}
