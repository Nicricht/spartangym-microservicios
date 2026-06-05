package com.spartangym.reservas.repository;

import com.spartangym.reservas.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Integer> {

    List<Reserva> findByUsuarioId(Integer usuarioId);

    List<Reserva> findByClaseId(Integer claseId);

    List<Reserva> findByFechaReserva(LocalDate fechaReserva);

    List<Reserva> findByEstadoIgnoreCase(String estado);

    List<Reserva> findByUsuarioIdAndFechaReserva(Integer usuarioId, LocalDate fechaReserva);
}