package com.spartangym.planes.config;

import com.spartangym.planes.model.Membresia;
import com.spartangym.planes.model.Plan;
import com.spartangym.planes.repository.MembresiaRepository;
import com.spartangym.planes.repository.PlanRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final PlanRepository planRepository;
    private final MembresiaRepository membresiaRepository;

    public DataLoader(
            PlanRepository planRepository,
            MembresiaRepository membresiaRepository
    ) {
        this.planRepository = planRepository;
        this.membresiaRepository = membresiaRepository;
    }

    @Override
    public void run(String... args) {

        if (planRepository.count() > 0 || membresiaRepository.count() > 0) {
            System.out.println("MS PLANES | DataLoader: los datos ya existen, no se cargan duplicados.");
            return;
        }

        Plan planMensual = crearPlan(
                "Plan Mensual",
                "Acceso al gimnasio por 30 dias",
                29990.0,
                30,
                "ACTIVO"
        );

        Plan planTrimestral = crearPlan(
                "Plan Trimestral",
                "Acceso al gimnasio por 90 dias",
                79990.0,
                90,
                "ACTIVO"
        );

        Plan planAnual = crearPlan(
                "Plan Anual",
                "Acceso al gimnasio por 365 dias",
                249990.0,
                365,
                "ACTIVO"
        );

        Plan planEstudiante = crearPlan(
                "Plan Estudiante",
                "Plan con descuento para estudiantes",
                19990.0,
                30,
                "ACTIVO"
        );

        Plan planFull = crearPlan(
                "Plan Full",
                "Acceso completo a gimnasio, clases y beneficios",
                39990.0,
                30,
                "ACTIVO"
        );

        Plan planPromocional = crearPlan(
                "Plan Promocional Inactivo",
                "Plan antiguo de promocion, actualmente desactivado",
                9990.0,
                15,
                "INACTIVO"
        );

        planMensual = planRepository.save(planMensual);
        planTrimestral = planRepository.save(planTrimestral);
        planAnual = planRepository.save(planAnual);
        planEstudiante = planRepository.save(planEstudiante);
        planFull = planRepository.save(planFull);
        planPromocional = planRepository.save(planPromocional);

        LocalDate hoy = LocalDate.now();

        Membresia membresiaUsuario1 = crearMembresia(
                1,
                planMensual.getId(),
                hoy.minusDays(5),
                hoy.minusDays(5).plusDays(planMensual.getDuracionDias()),
                "ACTIVA"
        );

        Membresia membresiaUsuario2 = crearMembresia(
                2,
                planTrimestral.getId(),
                hoy.minusDays(10),
                hoy.minusDays(10).plusDays(planTrimestral.getDuracionDias()),
                "ACTIVA"
        );

        Membresia membresiaUsuario3 = crearMembresia(
                3,
                planFull.getId(),
                hoy.minusDays(1),
                hoy.minusDays(1).plusDays(planFull.getDuracionDias()),
                "ACTIVA"
        );

        Membresia membresiaUsuario4Expirada = crearMembresia(
                4,
                planMensual.getId(),
                hoy.minusDays(60),
                hoy.minusDays(30),
                "ACTIVA"
        );

        Membresia membresiaUsuario5Inactiva = crearMembresia(
                5,
                planEstudiante.getId(),
                hoy.minusDays(5),
                hoy.plusDays(25),
                "INACTIVA"
        );

        Membresia membresiaUsuario6Futura = crearMembresia(
                6,
                planAnual.getId(),
                hoy.plusDays(10),
                hoy.plusDays(10).plusDays(planAnual.getDuracionDias()),
                "ACTIVA"
        );

        membresiaRepository.saveAll(List.of(
                membresiaUsuario1,
                membresiaUsuario2,
                membresiaUsuario3,
                membresiaUsuario4Expirada,
                membresiaUsuario5Inactiva,
                membresiaUsuario6Futura
        ));

        System.out.println("MS PLANES | DataLoader: datos iniciales cargados correctamente.");
        System.out.println("MS PLANES | Planes cargados: 6");
        System.out.println("MS PLANES | Membresias cargadas: 6");
    }

    private Plan crearPlan(
            String nombre,
            String descripcion,
            Double precio,
            Integer duracionDias,
            String estado
    ) {
        Plan plan = new Plan();
        plan.setNombre(nombre);
        plan.setDescripcion(descripcion);
        plan.setPrecio(precio);
        plan.setDuracionDias(duracionDias);
        plan.setEstado(estado);

        return plan;
    }

    private Membresia crearMembresia(
            Integer usuarioId,
            Integer planId,
            LocalDate fechaInicio,
            LocalDate fechaFin,
            String estado
    ) {
        Membresia membresia = new Membresia();
        membresia.setUsuarioId(usuarioId);
        membresia.setPlanId(planId);
        membresia.setFechaInicio(fechaInicio);
        membresia.setFechaFin(fechaFin);
        membresia.setEstado(estado);

        return membresia;
    }
}