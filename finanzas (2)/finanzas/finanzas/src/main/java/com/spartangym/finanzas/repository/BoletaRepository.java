package com.spartangym.finanzas.repository;

import com.spartangym.finanzas.model.Boleta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BoletaRepository extends JpaRepository<Boleta, Integer> {

    Optional<Boleta> findByPagoId(Integer pagoId);

    Optional<Boleta> findByFolioIgnoreCase(String folio);
}