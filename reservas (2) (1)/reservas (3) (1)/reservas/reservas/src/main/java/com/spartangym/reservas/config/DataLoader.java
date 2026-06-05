package com.spartangym.reservas.config;

import com.spartangym.reservas.model.Reserva;
import com.spartangym.reservas.repository.ReservaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner cargarDatosReservas(ReservaRepository reservaRepository) {
        return args -> {

            if (reservaRepository.count() > 0) {
                System.out.println("MS Reservas: ya existen datos, no se cargaron reservas iniciales.");
                return;
            }

            Reserva reserva1 = new Reserva();
            reserva1.setUsuarioId(1);
            reserva1.setClaseId(1);
            reserva1.setFechaReserva(LocalDate.now().plusDays(1));
            reserva1.setEstado("ACTIVA");
            reserva1.setFechaCreacion(LocalDateTime.now());

            Reserva reserva2 = new Reserva();
            reserva2.setUsuarioId(2);
            reserva2.setClaseId(2);
            reserva2.setFechaReserva(LocalDate.now().plusDays(2));
            reserva2.setEstado("ACTIVA");
            reserva2.setFechaCreacion(LocalDateTime.now());

            Reserva reserva3 = new Reserva();
            reserva3.setUsuarioId(3);
            reserva3.setClaseId(1);
            reserva3.setFechaReserva(LocalDate.now().plusDays(3));
            reserva3.setEstado("ACTIVA");
            reserva3.setFechaCreacion(LocalDateTime.now());

            Reserva reserva4 = new Reserva();
            reserva4.setUsuarioId(1);
            reserva4.setClaseId(3);
            reserva4.setFechaReserva(LocalDate.now().plusDays(4));
            reserva4.setEstado("CANCELADA");
            reserva4.setFechaCreacion(LocalDateTime.now());

            Reserva reserva5 = new Reserva();
            reserva5.setUsuarioId(2);
            reserva5.setClaseId(4);
            reserva5.setFechaReserva(LocalDate.now().plusDays(5));
            reserva5.setEstado("ACTIVA");
            reserva5.setFechaCreacion(LocalDateTime.now());

            reservaRepository.saveAll(List.of(
                    reserva1,
                    reserva2,
                    reserva3,
                    reserva4,
                    reserva5
            ));

            System.out.println("MS Reservas: datos iniciales cargados correctamente.");
        };
    }
}