package com.spartangym.clase.controller;

import com.spartangym.clase.service.ClaseService;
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

@WebMvcTest(ClaseController.class)
@AutoConfigureMockMvc(addFilters = false)
class ClaseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ClaseService service;

    @Test
    void listarClasesSinDatos() throws Exception {
        when(service.listarClases()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/v1/clases"))
                .andExpect(status().isNoContent());

        verify(service).listarClases();
    }
}
