package com.spartangym.planes.service;

import com.spartangym.planes.dto.MembresiaCreateDTO;
import com.spartangym.planes.dto.PlanCreateDTO;
import com.spartangym.planes.model.Membresia;
import com.spartangym.planes.model.Plan;
import com.spartangym.planes.repository.MembresiaRepository;
import com.spartangym.planes.repository.PlanRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PlanServiceTest {

    @Mock
    private PlanRepository planRepository;
    @Mock
    private MembresiaRepository membresiaRepository;
    @InjectMocks
    private PlanService service;

    @Test
    void crudPlanesFunciona() {
        Plan plan = plan();
        when(planRepository.findAll()).thenReturn(List.of(plan));
        when(planRepository.findById(1)).thenReturn(Optional.of(plan));
        when(planRepository.findById(99)).thenReturn(Optional.empty());
        when(planRepository.findByEstadoIgnoreCase("ACTIVO")).thenReturn(List.of(plan));
        when(planRepository.findByNombreIgnoreCase("Mensual")).thenReturn(Optional.empty());
        when(planRepository.save(any(Plan.class))).thenAnswer(invocation -> {
            Plan guardado = invocation.getArgument(0);
            if (guardado.getId() == null) {
                guardado.setId(1);
            }
            return guardado;
        });

        assertEquals(1, service.listarPlanes().size());
        assertTrue(service.buscarPlanPorId(1).isPresent());
        assertTrue(service.buscarPlanPorId(99).isEmpty());
        assertEquals(1, service.buscarPlanesPorEstado("ACTIVO").size());
        assertEquals("Mensual", service.crearPlan(planDto()).getNombre());
        assertTrue(service.actualizarPlan(1, planDto()).isPresent());
        assertTrue(service.actualizarPlan(99, planDto()).isEmpty());
        assertEquals("INACTIVO", service.desactivarPlan(1).orElseThrow().getEstado());
        assertEquals("ACTIVO", service.activarPlan(1).orElseThrow().getEstado());
        assertTrue(service.eliminarPlan(1));
        assertFalse(service.eliminarPlan(99));
        verify(planRepository).deleteById(1);
    }

    @Test
    void membresiasValidanPlanYVigencia() {
        Plan plan = plan();
        Membresia membresia = new Membresia(1, 10, plan, LocalDate.now(), LocalDate.now().plusDays(30), "ACTIVA");
        when(planRepository.findById(1)).thenReturn(Optional.of(plan));
        when(planRepository.findById(99)).thenReturn(Optional.empty());
        when(membresiaRepository.save(any(Membresia.class))).thenAnswer(invocation -> {
            Membresia guardada = invocation.getArgument(0);
            guardada.setId(1);
            return guardada;
        });
        when(membresiaRepository.findAll()).thenReturn(List.of(membresia));
        when(membresiaRepository.findById(1)).thenReturn(Optional.of(membresia));
        when(membresiaRepository.findById(99)).thenReturn(Optional.empty());
        when(membresiaRepository.findByUsuarioId(10)).thenReturn(List.of(membresia));
        when(membresiaRepository.findByPlan_Id(1)).thenReturn(List.of(membresia));
        when(membresiaRepository.findByUsuarioIdAndEstadoIgnoreCase(10, "ACTIVA")).thenReturn(List.of(membresia));
        when(membresiaRepository.findByUsuarioIdAndEstadoIgnoreCase(20, "ACTIVA")).thenReturn(List.of());

        assertEquals(1, service.crearMembresia(membresiaDto()).getPlanId());
        assertEquals(1, service.listarMembresias().size());
        assertTrue(service.buscarMembresiaPorId(1).isPresent());
        assertEquals(1, service.buscarMembresiasPorUsuario(10).size());
        assertEquals(1, service.buscarMembresiasPorPlan(1).size());
        assertTrue(service.buscarMembresiaVigente(10).getVigente());
        assertFalse(service.buscarMembresiaVigente(20).getVigente());
        assertEquals("INACTIVA", service.desactivarMembresia(1).orElseThrow().getEstado());
        assertEquals("ACTIVA", service.activarMembresia(1).orElseThrow().getEstado());
        assertTrue(service.activarMembresia(99).isEmpty());

        MembresiaCreateDTO inexistente = membresiaDto();
        inexistente.setPlanId(99);
        assertThrows(IllegalArgumentException.class, () -> service.crearMembresia(inexistente));
        plan.setEstado("INACTIVO");
        assertThrows(IllegalArgumentException.class, () -> service.crearMembresia(membresiaDto()));
    }

    private Plan plan() {
        return new Plan(1, "Mensual", "Plan de 30 días", 29990.0, 30, "ACTIVO");
    }

    private PlanCreateDTO planDto() {
        PlanCreateDTO dto = new PlanCreateDTO();
        dto.setNombre("Mensual");
        dto.setDescripcion("Plan de 30 días");
        dto.setPrecio(29990.0);
        dto.setDuracionDias(30);
        return dto;
    }

    private MembresiaCreateDTO membresiaDto() {
        MembresiaCreateDTO dto = new MembresiaCreateDTO();
        dto.setUsuarioId(10);
        dto.setPlanId(1);
        dto.setFechaInicio(LocalDate.now());
        return dto;
    }
}
