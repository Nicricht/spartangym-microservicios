package com.spartangym.planes.controller;

import com.spartangym.planes.dto.MembresiaCreateDTO;
import com.spartangym.planes.dto.MembresiaDTO;
import com.spartangym.planes.service.PlanService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MembresiaController.class)
@AutoConfigureMockMvc(addFilters = false)
class MembresiaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PlanService service;

    @Test
    void listarMembresias() throws Exception {
        MembresiaDTO membresia = new MembresiaDTO();
        membresia.setId(1);
        membresia.setUsuarioId(10);
        membresia.setPlanId(2);
        membresia.setFechaInicio(LocalDate.of(2026, 6, 24));
        membresia.setFechaFin(LocalDate.of(2026, 7, 24));
        membresia.setEstado("ACTIVA");

        when(service.listarMembresias()).thenReturn(List.of(membresia));

        mockMvc.perform(get("/api/v1/membresias"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].usuarioId").value(10))
                .andExpect(jsonPath("$[0].estado").value("ACTIVA"));

        verify(service).listarMembresias();
    }

    @Test
    void crearMembresia() throws Exception {
        String membresiaJson = """
                {
                  "usuarioId": 10,
                  "planId": 2,
                  "fechaInicio": "2026-06-24"
                }
                """;

        MembresiaDTO membresiaCreada = new MembresiaDTO();
        membresiaCreada.setId(1);
        membresiaCreada.setUsuarioId(10);
        membresiaCreada.setPlanId(2);
        membresiaCreada.setFechaInicio(LocalDate.of(2026, 6, 24));
        membresiaCreada.setFechaFin(LocalDate.of(2026, 9, 22));
        membresiaCreada.setEstado("ACTIVA");

        when(service.crearMembresia(any(MembresiaCreateDTO.class))).thenReturn(membresiaCreada);

        mockMvc.perform(post("/api/v1/membresias")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(membresiaJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.estado").value("ACTIVA"));

        verify(service).crearMembresia(any(MembresiaCreateDTO.class));
    }
}
