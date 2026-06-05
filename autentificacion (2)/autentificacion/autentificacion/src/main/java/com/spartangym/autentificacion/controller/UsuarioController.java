package com.spartangym.autentificacion.controller;

import com.spartangym.autentificacion.dto.CambioRolDTO;
import com.spartangym.autentificacion.dto.UsuarioDTO;
import com.spartangym.autentificacion.dto.UsuarioResumenDTO;
import com.spartangym.autentificacion.dto.UsuarioUpdateDTO;
import com.spartangym.autentificacion.model.Rol;
import com.spartangym.autentificacion.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> listar() {
        List<UsuarioDTO> usuarios = service.listar();

        if (usuarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> buscarPorId(@PathVariable Integer id) {
        Optional<UsuarioDTO> usuario = service.buscarPorId(id);

        if (usuario.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario.get());
    }

    @GetMapping("/{id}/resumen")
    public ResponseEntity<UsuarioResumenDTO> buscarResumenPorId(@PathVariable Integer id) {
        Optional<UsuarioResumenDTO> usuario = service.buscarResumenPorId(id);

        if (usuario.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario.get());
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UsuarioDTO> buscarPorEmail(@PathVariable String email) {
        Optional<UsuarioDTO> usuario = service.buscarPorEmail(email);

        if (usuario.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario.get());
    }

    @GetMapping("/rol/{rol}")
    public ResponseEntity<List<UsuarioDTO>> buscarPorRol(@PathVariable Rol rol) {
        List<UsuarioDTO> usuarios = service.buscarPorRol(rol);

        if (usuarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<UsuarioDTO>> buscarPorEstado(@PathVariable String estado) {
        List<UsuarioDTO> usuarios = service.buscarPorEstado(estado);

        if (usuarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(usuarios);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody UsuarioUpdateDTO dto
    ) {
        Optional<UsuarioDTO> usuario = service.actualizar(id, dto);

        if (usuario.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario.get());
    }

    @PutMapping("/{id}/rol")
    public ResponseEntity<UsuarioDTO> cambiarRol(
            @PathVariable Integer id,
            @Valid @RequestBody CambioRolDTO dto
    ) {
        Optional<UsuarioDTO> usuario = service.cambiarRol(id, dto);

        if (usuario.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario.get());
    }

    @PutMapping("/{id}/desactivar")
    public ResponseEntity<UsuarioDTO> desactivar(@PathVariable Integer id) {
        Optional<UsuarioDTO> usuario = service.desactivar(id);

        if (usuario.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario.get());
    }

    @PutMapping("/{id}/activar")
    public ResponseEntity<UsuarioDTO> activar(@PathVariable Integer id) {
        Optional<UsuarioDTO> usuario = service.activar(id);

        if (usuario.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario.get());
    }
}