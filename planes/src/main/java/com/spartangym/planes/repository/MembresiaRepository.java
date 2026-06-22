package com.spartangym.planes.repository;

import com.spartangym.planes.model.Membresia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MembresiaRepository extends JpaRepository<Membresia, Integer> {

    List<Membresia> findByUsuarioId(Integer usuarioId);

    List<Membresia> findByPlanId(Integer planId);

    List<Membresia> findByUsuarioIdAndEstadoIgnoreCase(Integer usuarioId, String estado);

    List<Membresia> findByEstadoIgnoreCase(String estado);
}