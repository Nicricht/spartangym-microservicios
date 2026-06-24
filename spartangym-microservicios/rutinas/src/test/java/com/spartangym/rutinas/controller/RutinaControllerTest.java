package com.spartangym.rutinas.controller;

import com.spartangym.rutinas.service.RutinaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RutinaController.class)
@AutoConfigureMockMvc(addFilters = false)
class RutinaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RutinaService service;

    @Test
    void listarRutinasSinDatos() throws Exception {
        when(service.listarRutinas()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/v1/rutinas"))
                .andExpect(status().isNoContent());

        verify(service).listarRutinas();
    }
}
