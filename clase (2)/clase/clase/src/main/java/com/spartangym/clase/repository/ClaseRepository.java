package com.spartangym.clase.repository;

import com.spartangym.clase.model.Clase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClaseRepository extends JpaRepository<Clase, Integer> {

    Optional<Clase> findByNombreIgnoreCase(String nombre);

    List<Clase> findByCategoriaIgnoreCase(String categoria);

    List<Clase> findByInstructorId(Integer instructorId);

    List<Clase> findByEstadoIgnoreCase(String estado);
}