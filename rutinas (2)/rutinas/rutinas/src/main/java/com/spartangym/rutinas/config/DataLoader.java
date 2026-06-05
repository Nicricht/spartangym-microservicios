package com.spartangym.rutinas.config;

import com.spartangym.rutinas.model.AsignacionRutina;
import com.spartangym.rutinas.model.Ejercicio;
import com.spartangym.rutinas.model.Rutina;
import com.spartangym.rutinas.model.RutinaEjercicio;
import com.spartangym.rutinas.repository.AsignacionRutinaRepository;
import com.spartangym.rutinas.repository.EjercicioRepository;
import com.spartangym.rutinas.repository.RutinaEjercicioRepository;
import com.spartangym.rutinas.repository.RutinaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarDatosRutinas(
            RutinaRepository rutinaRepository,
            EjercicioRepository ejercicioRepository,
            RutinaEjercicioRepository rutinaEjercicioRepository,
            AsignacionRutinaRepository asignacionRutinaRepository
    ) {
        return args -> {

            if (rutinaRepository.count() > 0 ||
                    ejercicioRepository.count() > 0 ||
                    rutinaEjercicioRepository.count() > 0 ||
                    asignacionRutinaRepository.count() > 0) {

                System.out.println("MS Rutinas: datos iniciales ya existen. No se cargaron datos duplicados.");
                return;
            }

            System.out.println("MS Rutinas: cargando datos iniciales...");

            /*
             * Estos IDs vienen desde el Microservicio Autentificación.
             * Rutinas NO guarda usuarios completos.
             * Solo guarda IDs externos.
             */
            Integer socioJuanId = 1;
            Integer entrenadorAdminId = 2;
            Integer socioMariaId = 3;
            Integer entrenadorProfesorId = 4;

            /*
             * EJERCICIOS
             * Pertenecen al Microservicio Rutinas.
             * Tabla: ejercicio
             */

            Ejercicio pressBanca = new Ejercicio();
            pressBanca.setNombre("Press banca");
            pressBanca.setGrupoMuscular("Pecho");
            pressBanca.setDescripcion("Ejercicio de empuje para trabajar pectoral, hombro anterior y tríceps.");
            pressBanca.setEstado("ACTIVO");
            pressBanca = ejercicioRepository.save(pressBanca);

            Ejercicio sentadilla = new Ejercicio();
            sentadilla.setNombre("Sentadilla");
            sentadilla.setGrupoMuscular("Piernas");
            sentadilla.setDescripcion("Ejercicio compuesto para trabajar cuádriceps, glúteos, femorales y zona media.");
            sentadilla.setEstado("ACTIVO");
            sentadilla = ejercicioRepository.save(sentadilla);

            Ejercicio remoBarra = new Ejercicio();
            remoBarra.setNombre("Remo con barra");
            remoBarra.setGrupoMuscular("Espalda");
            remoBarra.setDescripcion("Ejercicio de tracción para trabajar dorsales, romboides y bíceps.");
            remoBarra.setEstado("ACTIVO");
            remoBarra = ejercicioRepository.save(remoBarra);

            Ejercicio pesoMuerto = new Ejercicio();
            pesoMuerto.setNombre("Peso muerto");
            pesoMuerto.setGrupoMuscular("Cadena posterior");
            pesoMuerto.setDescripcion("Ejercicio compuesto para trabajar espalda baja, glúteos, femorales y fuerza general.");
            pesoMuerto.setEstado("ACTIVO");
            pesoMuerto = ejercicioRepository.save(pesoMuerto);

            Ejercicio plancha = new Ejercicio();
            plancha.setNombre("Plancha abdominal");
            plancha.setGrupoMuscular("Core");
            plancha.setDescripcion("Ejercicio isométrico para fortalecer abdomen, zona lumbar y estabilidad corporal.");
            plancha.setEstado("ACTIVO");
            plancha = ejercicioRepository.save(plancha);

            Ejercicio burpees = new Ejercicio();
            burpees.setNombre("Burpees");
            burpees.setGrupoMuscular("Cardio");
            burpees.setDescripcion("Ejercicio metabólico de cuerpo completo para mejorar resistencia y coordinación.");
            burpees.setEstado("ACTIVO");
            burpees = ejercicioRepository.save(burpees);

            Ejercicio curlBiceps = new Ejercicio();
            curlBiceps.setNombre("Curl de bíceps");
            curlBiceps.setGrupoMuscular("Bíceps");
            curlBiceps.setDescripcion("Ejercicio de aislamiento para fortalecer el bíceps braquial.");
            curlBiceps.setEstado("ACTIVO");
            curlBiceps = ejercicioRepository.save(curlBiceps);

            Ejercicio ejercicioInactivo = new Ejercicio();
            ejercicioInactivo.setNombre("Dominadas asistidas antiguas");
            ejercicioInactivo.setGrupoMuscular("Espalda");
            ejercicioInactivo.setDescripcion("Ejercicio desactivado porque será reemplazado por una versión actualizada.");
            ejercicioInactivo.setEstado("INACTIVO");
            ejercicioRepository.save(ejercicioInactivo);

            /*
             * RUTINAS
             * Pertenecen al Microservicio Rutinas.
             * Tabla: rutina
             * entrenadorId viene desde MS Autentificación.
             */

            Rutina rutinaHipertrofia = new Rutina();
            rutinaHipertrofia.setNombre("Rutina hipertrofia pecho");
            rutinaHipertrofia.setObjetivo("Aumentar masa muscular");
            rutinaHipertrofia.setNivel("INTERMEDIO");
            rutinaHipertrofia.setEntrenadorId(entrenadorProfesorId);
            rutinaHipertrofia.setEstado("ACTIVA");
            rutinaHipertrofia = rutinaRepository.save(rutinaHipertrofia);

            Rutina rutinaFullBody = new Rutina();
            rutinaFullBody.setNombre("Rutina full body principiante");
            rutinaFullBody.setObjetivo("Adaptación general");
            rutinaFullBody.setNivel("PRINCIPIANTE");
            rutinaFullBody.setEntrenadorId(entrenadorProfesorId);
            rutinaFullBody.setEstado("ACTIVA");
            rutinaFullBody = rutinaRepository.save(rutinaFullBody);

            Rutina rutinaFuerza = new Rutina();
            rutinaFuerza.setNombre("Rutina fuerza tren inferior");
            rutinaFuerza.setObjetivo("Aumentar fuerza");
            rutinaFuerza.setNivel("AVANZADO");
            rutinaFuerza.setEntrenadorId(entrenadorAdminId);
            rutinaFuerza.setEstado("ACTIVA");
            rutinaFuerza = rutinaRepository.save(rutinaFuerza);

            Rutina rutinaCardio = new Rutina();
            rutinaCardio.setNombre("Rutina resistencia cardiovascular");
            rutinaCardio.setObjetivo("Mejorar resistencia");
            rutinaCardio.setNivel("INTERMEDIO");
            rutinaCardio.setEntrenadorId(entrenadorProfesorId);
            rutinaCardio.setEstado("ACTIVA");
            rutinaCardio = rutinaRepository.save(rutinaCardio);

            Rutina rutinaInactiva = new Rutina();
            rutinaInactiva.setNombre("Rutina antigua de definición");
            rutinaInactiva.setObjetivo("Definición muscular");
            rutinaInactiva.setNivel("INTERMEDIO");
            rutinaInactiva.setEntrenadorId(entrenadorProfesorId);
            rutinaInactiva.setEstado("INACTIVA");
            rutinaRepository.save(rutinaInactiva);

            /*
             * RUTINA_EJERCICIO
             * Pertenecen al Microservicio Rutinas.
             * Tabla: rutina_ejercicio
             * Conectan rutinas con ejercicios.
             */

            RutinaEjercicio detalle1 = new RutinaEjercicio();
            detalle1.setRutinaId(rutinaHipertrofia.getId());
            detalle1.setEjercicioId(pressBanca.getId());
            detalle1.setSeries(4);
            detalle1.setRepeticiones(10);
            detalle1.setDescansoSegundos(90);
            rutinaEjercicioRepository.save(detalle1);

            RutinaEjercicio detalle2 = new RutinaEjercicio();
            detalle2.setRutinaId(rutinaHipertrofia.getId());
            detalle2.setEjercicioId(remoBarra.getId());
            detalle2.setSeries(4);
            detalle2.setRepeticiones(12);
            detalle2.setDescansoSegundos(90);
            rutinaEjercicioRepository.save(detalle2);

            RutinaEjercicio detalle3 = new RutinaEjercicio();
            detalle3.setRutinaId(rutinaFullBody.getId());
            detalle3.setEjercicioId(sentadilla.getId());
            detalle3.setSeries(3);
            detalle3.setRepeticiones(12);
            detalle3.setDescansoSegundos(60);
            rutinaEjercicioRepository.save(detalle3);

            RutinaEjercicio detalle4 = new RutinaEjercicio();
            detalle4.setRutinaId(rutinaFullBody.getId());
            detalle4.setEjercicioId(pressBanca.getId());
            detalle4.setSeries(3);
            detalle4.setRepeticiones(10);
            detalle4.setDescansoSegundos(60);
            rutinaEjercicioRepository.save(detalle4);

            RutinaEjercicio detalle5 = new RutinaEjercicio();
            detalle5.setRutinaId(rutinaFullBody.getId());
            detalle5.setEjercicioId(plancha.getId());
            detalle5.setSeries(3);
            detalle5.setRepeticiones(1);
            detalle5.setDescansoSegundos(45);
            rutinaEjercicioRepository.save(detalle5);

            RutinaEjercicio detalle6 = new RutinaEjercicio();
            detalle6.setRutinaId(rutinaFuerza.getId());
            detalle6.setEjercicioId(sentadilla.getId());
            detalle6.setSeries(5);
            detalle6.setRepeticiones(5);
            detalle6.setDescansoSegundos(180);
            rutinaEjercicioRepository.save(detalle6);

            RutinaEjercicio detalle7 = new RutinaEjercicio();
            detalle7.setRutinaId(rutinaFuerza.getId());
            detalle7.setEjercicioId(pesoMuerto.getId());
            detalle7.setSeries(5);
            detalle7.setRepeticiones(5);
            detalle7.setDescansoSegundos(180);
            rutinaEjercicioRepository.save(detalle7);

            RutinaEjercicio detalle8 = new RutinaEjercicio();
            detalle8.setRutinaId(rutinaCardio.getId());
            detalle8.setEjercicioId(burpees.getId());
            detalle8.setSeries(4);
            detalle8.setRepeticiones(15);
            detalle8.setDescansoSegundos(45);
            rutinaEjercicioRepository.save(detalle8);

            RutinaEjercicio detalle9 = new RutinaEjercicio();
            detalle9.setRutinaId(rutinaCardio.getId());
            detalle9.setEjercicioId(plancha.getId());
            detalle9.setSeries(4);
            detalle9.setRepeticiones(1);
            detalle9.setDescansoSegundos(30);
            rutinaEjercicioRepository.save(detalle9);

            RutinaEjercicio detalle10 = new RutinaEjercicio();
            detalle10.setRutinaId(rutinaHipertrofia.getId());
            detalle10.setEjercicioId(curlBiceps.getId());
            detalle10.setSeries(3);
            detalle10.setRepeticiones(12);
            detalle10.setDescansoSegundos(60);
            rutinaEjercicioRepository.save(detalle10);

            /*
             * ASIGNACIONES DE RUTINA
             * Pertenecen al Microservicio Rutinas.
             * Tabla: asignacion_rutina
             * usuarioId viene desde MS Autentificación.
             */

            AsignacionRutina asignacion1 = new AsignacionRutina();
            asignacion1.setRutinaId(rutinaHipertrofia.getId());
            asignacion1.setUsuarioId(socioJuanId);
            asignacion1.setFechaAsignacion(LocalDate.now());
            asignacion1.setEstado("ACTIVA");
            asignacionRutinaRepository.save(asignacion1);

            AsignacionRutina asignacion2 = new AsignacionRutina();
            asignacion2.setRutinaId(rutinaFullBody.getId());
            asignacion2.setUsuarioId(socioMariaId);
            asignacion2.setFechaAsignacion(LocalDate.now().minusDays(2));
            asignacion2.setEstado("ACTIVA");
            asignacionRutinaRepository.save(asignacion2);

            AsignacionRutina asignacion3 = new AsignacionRutina();
            asignacion3.setRutinaId(rutinaCardio.getId());
            asignacion3.setUsuarioId(socioJuanId);
            asignacion3.setFechaAsignacion(LocalDate.now().minusDays(7));
            asignacion3.setEstado("INACTIVA");
            asignacionRutinaRepository.save(asignacion3);

            System.out.println("MS Rutinas: datos iniciales cargados correctamente.");
        };
    }
}