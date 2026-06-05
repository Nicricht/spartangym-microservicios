package com.spartangym.resenas.repository;

import com.spartangym.resenas.model.Resena;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResenaRepository extends JpaRepository<Resena, Integer> {

    List<Resena> findByUsuarioId(Integer usuarioId);

    List<Resena> findByClaseId(Integer claseId);

    List<Resena> findByProfesorId(Integer profesorId);

    List<Resena> findByTipoResenaIgnoreCase(String tipoResena);

    List<Resena> findByEstadoIgnoreCase(String estado);

    List<Resena> findByUsuarioIdAndEstadoIgnoreCase(Integer usuarioId, String estado);
}