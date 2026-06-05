package com.spartangym.finanzas.repository;

import com.spartangym.finanzas.model.Deuda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeudaRepository extends JpaRepository<Deuda, Integer> {

    List<Deuda> findByUsuarioId(Integer usuarioId);

    List<Deuda> findByEstadoIgnoreCase(String estado);

    List<Deuda> findByUsuarioIdAndEstadoIgnoreCase(Integer usuarioId, String estado);
}