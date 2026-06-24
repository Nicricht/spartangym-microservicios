package com.spartangym.finanzas.controller;

import com.spartangym.finanzas.service.FinanzasService;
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

@WebMvcTest(PagoController.class)
@AutoConfigureMockMvc(addFilters = false)
class PagoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FinanzasService service;

    @Test
    void listarPagosSinDatos() throws Exception {
        when(service.listarPagos()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/v1/pagos"))
                .andExpect(status().isNoContent());

        verify(service).listarPagos();
    }
}
