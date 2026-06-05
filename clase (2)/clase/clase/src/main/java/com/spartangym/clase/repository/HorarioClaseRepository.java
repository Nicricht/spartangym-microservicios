package com.spartangym.clase.repository;

import com.spartangym.clase.model.HorarioClase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface HorarioClaseRepository extends JpaRepository<HorarioClase, Integer> {

    List<HorarioClase> findByClaseId(Integer claseId);

    List<HorarioClase> findByFecha(LocalDate fecha);

    List<HorarioClase> findByEstadoIgnoreCase(String estado);
}