package com.spartangym.autentificacion.controller;

import com.spartangym.autentificacion.dto.LoginDTO;
import com.spartangym.autentificacion.dto.LoginResponseDTO;
import com.spartangym.autentificacion.model.Rol;
import com.spartangym.autentificacion.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AuthService service;

    @Test
    void loginCorrecto() throws Exception {
        String loginJson = """
                {
                  "email": "admin@spartangym.cl",
                  "password": "Password123"
                }
                """;

        LoginResponseDTO respuesta = new LoginResponseDTO(
                1,
                "Admin Spartan",
                "admin@spartangym.cl",
                Rol.ADMIN,
                "token-demo"
        );

        when(service.login(any(LoginDTO.class))).thenReturn(respuesta);

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("token-demo"));

        verify(service).login(any(LoginDTO.class));
    }
}
