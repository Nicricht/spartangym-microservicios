package com.spartangym.asistencia.repository;

import com.spartangym.asistencia.model.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AsistenciaRepository extends JpaRepository<Asistencia, Integer> {

    List<Asistencia> findByUsuarioId(Integer usuarioId);

    List<Asistencia> findByFecha(LocalDate fecha);

    List<Asistencia> findByReservaId(Integer reservaId);

    List<Asistencia> findByEstadoIgnoreCase(String estado);

    List<Asistencia> findByUsuarioIdAndFecha(Integer usuarioId, LocalDate fecha);
}