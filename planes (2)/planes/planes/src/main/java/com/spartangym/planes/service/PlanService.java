package com.spartangym.planes.service;

import com.spartangym.planes.dto.MembresiaCreateDTO;
import com.spartangym.planes.dto.MembresiaDTO;
import com.spartangym.planes.dto.MembresiaVigenteDTO;
import com.spartangym.planes.dto.PlanCreateDTO;
import com.spartangym.planes.dto.PlanDTO;
import com.spartangym.planes.model.Membresia;
import com.spartangym.planes.model.Plan;
import com.spartangym.planes.repository.MembresiaRepository;
import com.spartangym.planes.repository.PlanRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PlanService {

    private final PlanRepository planRepository;
    private final MembresiaRepository membresiaRepository;

    public PlanService(
            PlanRepository planRepository,
            MembresiaRepository membresiaRepository
    ) {
        this.planRepository = planRepository;
        this.membresiaRepository = membresiaRepository;
    }

    public List<PlanDTO> listarPlanes() {
        List<Plan> planes = planRepository.findAll();
        List<PlanDTO> respuesta = new ArrayList<>();

        for (Plan plan : planes) {
            respuesta.add(convertirPlanADTO(plan));
        }

        return respuesta;
    }

    public Optional<PlanDTO> buscarPlanPorId(Integer id) {
        Optional<Plan> plan = planRepository.findById(id);

        if (plan.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirPlanADTO(plan.get()));
    }

    public List<PlanDTO> buscarPlanesPorEstado(String estado) {
        List<Plan> planes = planRepository.findByEstadoIgnoreCase(estado);
        List<PlanDTO> respuesta = new ArrayList<>();

        for (Plan plan : planes) {
            respuesta.add(convertirPlanADTO(plan));
        }

        return respuesta;
    }

    public PlanDTO crearPlan(PlanCreateDTO dto) {
        Optional<Plan> planExistente = planRepository.findByNombreIgnoreCase(dto.getNombre());

        if (planExistente.isPresent()) {
            throw new IllegalArgumentException("Ya existe un plan con ese nombre");
        }

        Plan plan = new Plan();
        plan.setNombre(dto.getNombre());
        plan.setDescripcion(dto.getDescripcion());
        plan.setPrecio(dto.getPrecio());
        plan.setDuracionDias(dto.getDuracionDias());
        plan.setEstado("ACTIVO");

        Plan guardado = planRepository.save(plan);

        return convertirPlanADTO(guardado);
    }

    public Optional<PlanDTO> actualizarPlan(Integer id, PlanCreateDTO dto) {
        Optional<Plan> planOpt = planRepository.findById(id);

        if (planOpt.isEmpty()) {
            return Optional.empty();
        }

        Plan plan = planOpt.get();
        plan.setNombre(dto.getNombre());
        plan.setDescripcion(dto.getDescripcion());
        plan.setPrecio(dto.getPrecio());
        plan.setDuracionDias(dto.getDuracionDias());

        Plan actualizado = planRepository.save(plan);

        return Optional.of(convertirPlanADTO(actualizado));
    }

    public Optional<PlanDTO> activarPlan(Integer id) {
        Optional<Plan> planOpt = planRepository.findById(id);

        if (planOpt.isEmpty()) {
            return Optional.empty();
        }

        Plan plan = planOpt.get();
        plan.setEstado("ACTIVO");

        Plan actualizado = planRepository.save(plan);

        return Optional.of(convertirPlanADTO(actualizado));
    }

    public Optional<PlanDTO> desactivarPlan(Integer id) {
        Optional<Plan> planOpt = planRepository.findById(id);

        if (planOpt.isEmpty()) {
            return Optional.empty();
        }

        Plan plan = planOpt.get();
        plan.setEstado("INACTIVO");

        Plan actualizado = planRepository.save(plan);

        return Optional.of(convertirPlanADTO(actualizado));
    }

    public boolean eliminarPlan(Integer id) {
        Optional<Plan> plan = planRepository.findById(id);

        if (plan.isEmpty()) {
            return false;
        }

        planRepository.deleteById(id);
        return true;
    }

    public List<MembresiaDTO> listarMembresias() {
        List<Membresia> membresias = membresiaRepository.findAll();
        List<MembresiaDTO> respuesta = new ArrayList<>();

        for (Membresia membresia : membresias) {
            respuesta.add(convertirMembresiaADTO(membresia));
        }

        return respuesta;
    }

    public Optional<MembresiaDTO> buscarMembresiaPorId(Integer id) {
        Optional<Membresia> membresia = membresiaRepository.findById(id);

        if (membresia.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirMembresiaADTO(membresia.get()));
    }

    public MembresiaDTO crearMembresia(MembresiaCreateDTO dto) {
        Optional<Plan> planOpt = planRepository.findById(dto.getPlanId());

        if (planOpt.isEmpty()) {
            throw new IllegalArgumentException("El plan indicado no existe");
        }

        Plan plan = planOpt.get();

        if (!"ACTIVO".equalsIgnoreCase(plan.getEstado())) {
            throw new IllegalArgumentException("El plan indicado no está activo");
        }

        Membresia membresia = new Membresia();
        membresia.setUsuarioId(dto.getUsuarioId());
        membresia.setPlanId(dto.getPlanId());
        membresia.setFechaInicio(dto.getFechaInicio());
        membresia.setFechaFin(dto.getFechaInicio().plusDays(plan.getDuracionDias()));
        membresia.setEstado("ACTIVA");

        Membresia guardada = membresiaRepository.save(membresia);

        return convertirMembresiaADTO(guardada);
    }

    public List<MembresiaDTO> buscarMembresiasPorUsuario(Integer usuarioId) {
        List<Membresia> membresias = membresiaRepository.findByUsuarioId(usuarioId);
        List<MembresiaDTO> respuesta = new ArrayList<>();

        for (Membresia membresia : membresias) {
            respuesta.add(convertirMembresiaADTO(membresia));
        }

        return respuesta;
    }

    public List<MembresiaDTO> buscarMembresiasPorPlan(Integer planId) {
        List<Membresia> membresias = membresiaRepository.findByPlanId(planId);
        List<MembresiaDTO> respuesta = new ArrayList<>();

        for (Membresia membresia : membresias) {
            respuesta.add(convertirMembresiaADTO(membresia));
        }

        return respuesta;
    }

    public MembresiaVigenteDTO buscarMembresiaVigente(Integer usuarioId) {
        List<Membresia> membresias =
                membresiaRepository.findByUsuarioIdAndEstadoIgnoreCase(usuarioId, "ACTIVA");

        LocalDate hoy = LocalDate.now();

        for (Membresia membresia : membresias) {
            boolean vigentePorFecha =
                    !hoy.isBefore(membresia.getFechaInicio())
                            && !hoy.isAfter(membresia.getFechaFin());

            if (vigentePorFecha) {
                MembresiaVigenteDTO dto = new MembresiaVigenteDTO();
                dto.setUsuarioId(usuarioId);
                dto.setVigente(true);
                dto.setPlanId(membresia.getPlanId());
                dto.setFechaInicio(membresia.getFechaInicio());
                dto.setFechaFin(membresia.getFechaFin());

                Optional<Plan> plan = planRepository.findById(membresia.getPlanId());

                if (plan.isPresent()) {
                    dto.setNombrePlan(plan.get().getNombre());
                }

                return dto;
            }
        }

        MembresiaVigenteDTO dto = new MembresiaVigenteDTO();
        dto.setUsuarioId(usuarioId);
        dto.setVigente(false);
        dto.setPlanId(null);
        dto.setNombrePlan(null);
        dto.setFechaInicio(null);
        dto.setFechaFin(null);

        return dto;
    }

    public Optional<MembresiaDTO> activarMembresia(Integer id) {
        Optional<Membresia> membresiaOpt = membresiaRepository.findById(id);

        if (membresiaOpt.isEmpty()) {
            return Optional.empty();
        }

        Membresia membresia = membresiaOpt.get();
        membresia.setEstado("ACTIVA");

        Membresia actualizada = membresiaRepository.save(membresia);

        return Optional.of(convertirMembresiaADTO(actualizada));
    }

    public Optional<MembresiaDTO> desactivarMembresia(Integer id) {
        Optional<Membresia> membresiaOpt = membresiaRepository.findById(id);

        if (membresiaOpt.isEmpty()) {
            return Optional.empty();
        }

        Membresia membresia = membresiaOpt.get();
        membresia.setEstado("INACTIVA");

        Membresia actualizada = membresiaRepository.save(membresia);

        return Optional.of(convertirMembresiaADTO(actualizada));
    }

    private PlanDTO convertirPlanADTO(Plan plan) {
        PlanDTO dto = new PlanDTO();
        dto.setId(plan.getId());
        dto.setNombre(plan.getNombre());
        dto.setDescripcion(plan.getDescripcion());
        dto.setPrecio(plan.getPrecio());
        dto.setDuracionDias(plan.getDuracionDias());
        dto.setEstado(plan.getEstado());

        return dto;
    }

    private MembresiaDTO convertirMembresiaADTO(Membresia membresia) {
        MembresiaDTO dto = new MembresiaDTO();
        dto.setId(membresia.getId());
        dto.setUsuarioId(membresia.getUsuarioId());
        dto.setPlanId(membresia.getPlanId());
        dto.setFechaInicio(membresia.getFechaInicio());
        dto.setFechaFin(membresia.getFechaFin());
        dto.setEstado(membresia.getEstado());

        return dto;
    }
}