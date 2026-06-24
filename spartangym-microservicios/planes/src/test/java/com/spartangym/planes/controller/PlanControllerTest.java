package com.spartangym.planes.controller;

import com.spartangym.planes.dto.PlanCreateDTO;
import com.spartangym.planes.dto.PlanDTO;
import com.spartangym.planes.service.PlanService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PlanController.class)
@AutoConfigureMockMvc(addFilters = false)
class PlanControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PlanService service;

    @Test
    void listarPlanes() throws Exception {
        PlanDTO plan = new PlanDTO();
        plan.setId(1);
        plan.setNombre("Mensual");
        plan.setDescripcion("Acceso por 30 dias");
        plan.setPrecio(25000.0);
        plan.setDuracionDias(30);
        plan.setEstado("ACTIVO");

        when(service.listarPlanes()).thenReturn(List.of(plan));

        mockMvc.perform(get("/api/v1/planes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Mensual"))
                .andExpect(jsonPath("$[0].estado").value("ACTIVO"));

        verify(service).listarPlanes();
    }

    @Test
    void crearPlan() throws Exception {
        String planJson = """
                {
                  "nombre": "Trimestral",
                  "descripcion": "Acceso por 90 dias",
                  "precio": 65000,
                  "duracionDias": 90
                }
                """;

        PlanDTO planCreado = new PlanDTO();
        planCreado.setId(2);
        planCreado.setNombre("Trimestral");
        planCreado.setDescripcion("Acceso por 90 dias");
        planCreado.setPrecio(65000.0);
        planCreado.setDuracionDias(90);
        planCreado.setEstado("ACTIVO");

        when(service.crearPlan(any(PlanCreateDTO.class))).thenReturn(planCreado);

        mockMvc.perform(post("/api/v1/planes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(planJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.nombre").value("Trimestral"));

        verify(service).crearPlan(any(PlanCreateDTO.class));
    }
}
