package com.spartangym.clase.config;

import com.spartangym.clase.model.Clase;
import com.spartangym.clase.model.HorarioClase;
import com.spartangym.clase.repository.ClaseRepository;
import com.spartangym.clase.repository.HorarioClaseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarClasesYHorarios(
            ClaseRepository claseRepository,
            HorarioClaseRepository horarioClaseRepository
    ) {
        return args -> {

            if (claseRepository.count() > 0) {
                System.out.println("MS Clase: clases ya cargadas.");
                return;
            }

            Clase spinning = new Clase();
            spinning.setNombre("Spinning");
            spinning.setDescripcion("Clase cardiovascular en bicicleta");
            spinning.setCategoria("Cardio");
            spinning.setInstructorId(2);
            spinning.setCapacidadMaxima(20);
            spinning.setCuposDisponibles(20);
            spinning.setEstado("ACTIVA");

            Clase yoga = new Clase();
            yoga.setNombre("Yoga");
            yoga.setDescripcion("Clase de flexibilidad, respiración y control corporal");
            yoga.setCategoria("Bienestar");
            yoga.setInstructorId(3);
            yoga.setCapacidadMaxima(15);
            yoga.setCuposDisponibles(15);
            yoga.setEstado("ACTIVA");

            Clase boxeo = new Clase();
            boxeo.setNombre("Boxeo");
            boxeo.setDescripcion("Entrenamiento físico con técnicas básicas de boxeo");
            boxeo.setCategoria("Combate");
            boxeo.setInstructorId(2);
            boxeo.setCapacidadMaxima(18);
            boxeo.setCuposDisponibles(18);
            boxeo.setEstado("ACTIVA");

            Clase funcional = new Clase();
            funcional.setNombre("Funcional");
            funcional.setDescripcion("Entrenamiento de fuerza, resistencia y movilidad");
            funcional.setCategoria("Fuerza");
            funcional.setInstructorId(3);
            funcional.setCapacidadMaxima(25);
            funcional.setCuposDisponibles(25);
            funcional.setEstado("ACTIVA");

            claseRepository.saveAll(List.of(
                    spinning,
                    yoga,
                    boxeo,
                    funcional
            ));

            HorarioClase horario1 = new HorarioClase();
            horario1.setClaseId(spinning.getId());
            horario1.setFecha(LocalDate.of(2026, 6, 10));
            horario1.setHoraInicio(LocalTime.of(18, 0));
            horario1.setHoraFin(LocalTime.of(19, 0));
            horario1.setSala("Sala Cardio");
            horario1.setEstado("ACTIVO");

            HorarioClase horario2 = new HorarioClase();
            horario2.setClaseId(yoga.getId());
            horario2.setFecha(LocalDate.of(2026, 6, 10));
            horario2.setHoraInicio(LocalTime.of(10, 0));
            horario2.setHoraFin(LocalTime.of(11, 0));
            horario2.setSala("Sala Zen");
            horario2.setEstado("ACTIVO");

            HorarioClase horario3 = new HorarioClase();
            horario3.setClaseId(boxeo.getId());
            horario3.setFecha(LocalDate.of(2026, 6, 11));
            horario3.setHoraInicio(LocalTime.of(20, 0));
            horario3.setHoraFin(LocalTime.of(21, 0));
            horario3.setSala("Sala Combate");
            horario3.setEstado("ACTIVO");

            HorarioClase horario4 = new HorarioClase();
            horario4.setClaseId(funcional.getId());
            horario4.setFecha(LocalDate.of(2026, 6, 11));
            horario4.setHoraInicio(LocalTime.of(17, 0));
            horario4.setHoraFin(LocalTime.of(18, 0));
            horario4.setSala("Sala Funcional");
            horario4.setEstado("ACTIVO");

            horarioClaseRepository.saveAll(List.of(
                    horario1,
                    horario2,
                    horario3,
                    horario4
            ));

            System.out.println("MS Clase: clases y horarios base cargados correctamente.");
        };
    }
}