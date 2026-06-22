package com.spartangym.asistencia.config;

import com.spartangym.asistencia.model.Asistencia;
import com.spartangym.asistencia.repository.AsistenciaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalTime;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarDatosAsistencia(AsistenciaRepository repository) {
        return args -> {

            if (repository.count() > 0) {
                System.out.println("MS Asistencia: ya existen datos. No se cargaron datos iniciales.");
                return;
            }

            Asistencia asistencia1 = new Asistencia();
            asistencia1.setUsuarioId(1);
            asistencia1.setFecha(LocalDate.now().minusDays(3));
            asistencia1.setHoraEntrada(LocalTime.of(9, 0));
            asistencia1.setHoraSalida(LocalTime.of(11, 15));
            asistencia1.setTipo("GIMNASIO");
            asistencia1.setReservaId(null);
            asistencia1.setEstado("CERRADA");

            Asistencia asistencia2 = new Asistencia();
            asistencia2.setUsuarioId(2);
            asistencia2.setFecha(LocalDate.now().minusDays(2));
            asistencia2.setHoraEntrada(LocalTime.of(18, 30));
            asistencia2.setHoraSalida(LocalTime.of(19, 45));
            asistencia2.setTipo("CLASE");
            asistencia2.setReservaId(1);
            asistencia2.setEstado("CERRADA");

            Asistencia asistencia3 = new Asistencia();
            asistencia3.setUsuarioId(3);
            asistencia3.setFecha(LocalDate.now().minusDays(1));
            asistencia3.setHoraEntrada(LocalTime.of(7, 20));
            asistencia3.setHoraSalida(LocalTime.of(9, 5));
            asistencia3.setTipo("GIMNASIO");
            asistencia3.setReservaId(null);
            asistencia3.setEstado("CERRADA");

            Asistencia asistencia4 = new Asistencia();
            asistencia4.setUsuarioId(4);
            asistencia4.setFecha(LocalDate.now().minusDays(1));
            asistencia4.setHoraEntrada(LocalTime.of(17, 0));
            asistencia4.setHoraSalida(LocalTime.of(18, 10));
            asistencia4.setTipo("CLASE");
            asistencia4.setReservaId(2);
            asistencia4.setEstado("CERRADA");

            Asistencia asistencia5 = new Asistencia();
            asistencia5.setUsuarioId(5);
            asistencia5.setFecha(LocalDate.now());
            asistencia5.setHoraEntrada(LocalTime.of(10, 0));
            asistencia5.setHoraSalida(null);
            asistencia5.setTipo("GIMNASIO");
            asistencia5.setReservaId(null);
            asistencia5.setEstado("ABIERTA");

            repository.save(asistencia1);
            repository.save(asistencia2);
            repository.save(asistencia3);
            repository.save(asistencia4);
            repository.save(asistencia5);

            System.out.println("MS Asistencia: datos iniciales cargados correctamente.");
        };
    }
}