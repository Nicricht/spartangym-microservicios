package com.spartangym.finanzas.repository;

import com.spartangym.finanzas.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Integer> {

    List<Pago> findByUsuarioId(Integer usuarioId);

    List<Pago> findByPlanId(Integer planId);

    List<Pago> findByEstadoIgnoreCase(String estado);
}