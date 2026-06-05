package com.spartangym.rutinas.repository;

import com.spartangym.rutinas.model.RutinaEjercicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RutinaEjercicioRepository extends JpaRepository<RutinaEjercicio, Integer> {

    List<RutinaEjercicio> findByRutinaId(Integer rutinaId);

    List<RutinaEjercicio> findByEjercicioId(Integer ejercicioId);
}