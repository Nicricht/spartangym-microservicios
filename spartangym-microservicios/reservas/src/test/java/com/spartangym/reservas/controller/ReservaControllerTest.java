package com.spartangym.reservas.controller;

import com.spartangym.reservas.dto.ReservaDTO;
import com.spartangym.reservas.service.ReservaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ReservaController.class)
@AutoConfigureMockMvc(addFilters = false)
class ReservaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ReservaService service;

    @Test
    void listarReservasSinDatos() throws Exception {
        when(service.listar()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/v1/reservas"))
                .andExpect(status().isNoContent());

        verify(service).listar();
    }

    @Test
    void cancelarReserva() throws Exception {
        ReservaDTO reserva = new ReservaDTO();
        reserva.setId(1);
        reserva.setUsuarioId(10);
        reserva.setClaseId(5);
        reserva.setEstado("CANCELADA");

        when(service.cancelar(1)).thenReturn(Optional.of(reserva));

        mockMvc.perform(put("/api/v1/reservas/1/cancelar"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.estado").value("CANCELADA"));

        verify(service).cancelar(1);
    }

    @Test
    void eliminarReserva() throws Exception {
        when(service.eliminar(1)).thenReturn(true);

        mockMvc.perform(delete("/api/v1/reservas/1"))
                .andExpect(status().isNoContent());

        verify(service).eliminar(1);
    }
}
