package com.spartangym.rutinas.repository;

import com.spartangym.rutinas.model.Ejercicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EjercicioRepository extends JpaRepository<Ejercicio, Integer> {

    List<Ejercicio> findByGrupoMuscularIgnoreCase(String grupoMuscular);

    List<Ejercicio> findByEstadoIgnoreCase(String estado);
}