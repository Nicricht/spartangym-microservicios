package com.spartangym.rutinas.repository;

import com.spartangym.rutinas.model.Rutina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RutinaRepository extends JpaRepository<Rutina, Integer> {

    List<Rutina> findByEntrenadorId(Integer entrenadorId);

    List<Rutina> findByNivelIgnoreCase(String nivel);

    List<Rutina> findByObjetivoIgnoreCase(String objetivo);

    List<Rutina> findByEstadoIgnoreCase(String estado);
}