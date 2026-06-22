package com.spartangym.rutinas.repository;

import com.spartangym.rutinas.model.AsignacionRutina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AsignacionRutinaRepository extends JpaRepository<AsignacionRutina, Integer> {

    List<AsignacionRutina> findByUsuarioId(Integer usuarioId);

    List<AsignacionRutina> findByRutinaId(Integer rutinaId);

    List<AsignacionRutina> findByEstadoIgnoreCase(String estado);

    List<AsignacionRutina> findByUsuarioIdAndEstadoIgnoreCase(Integer usuarioId, String estado);
}