package com.spartangym.autentificacion.controller;

import com.spartangym.autentificacion.dto.LoginDTO;
import com.spartangym.autentificacion.dto.LoginResponseDTO;
import com.spartangym.autentificacion.dto.RegisterDTO;
import com.spartangym.autentificacion.dto.UsuarioDTO;
import com.spartangym.autentificacion.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Autenticacion", description = "Endpoints para registro e inicio de sesion")
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @Operation(summary = "Registrar usuario", description = "Crea un usuario con rol dentro del sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Usuario registrado"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos")
    })
    @PostMapping("/register")
    public ResponseEntity<UsuarioDTO> registrar(@Valid @RequestBody RegisterDTO dto) {
        UsuarioDTO usuario = service.registrar(dto);
        return ResponseEntity.status(201).body(usuario);
    }

    @Operation(summary = "Iniciar sesion", description = "Valida credenciales y retorna datos de sesion")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login correcto"),
            @ApiResponse(responseCode = "400", description = "Credenciales invalidas")
    })
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginDTO dto) {
        LoginResponseDTO respuesta = service.login(dto);
        return ResponseEntity.ok(respuesta);
    }
}
