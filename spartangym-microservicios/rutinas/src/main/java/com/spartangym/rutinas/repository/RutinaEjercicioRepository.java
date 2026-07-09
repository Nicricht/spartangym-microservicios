package com.spartangym.rutinas.repository;

import com.spartangym.rutinas.model.RutinaEjercicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RutinaEjercicioRepository extends JpaRepository<RutinaEjercicio, Integer> {

    List<RutinaEjercicio> findByRutina_Id(Integer rutinaId);

    List<RutinaEjercicio> findByEjercicio_Id(Integer ejercicioId);
}
