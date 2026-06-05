package com.spartangym.autentificacion.controller;

import com.spartangym.autentificacion.dto.LoginDTO;
import com.spartangym.autentificacion.dto.LoginResponseDTO;
import com.spartangym.autentificacion.dto.RegisterDTO;
import com.spartangym.autentificacion.dto.UsuarioDTO;
import com.spartangym.autentificacion.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<UsuarioDTO> registrar(@Valid @RequestBody RegisterDTO dto) {
        UsuarioDTO usuario = service.registrar(dto);
        return ResponseEntity.status(201).body(usuario);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginDTO dto) {
        LoginResponseDTO respuesta = service.login(dto);
        return ResponseEntity.ok(respuesta);
    }
}