package com.spartangym.notificaciones.controller;

import com.spartangym.notificaciones.dto.NotificacionCreateDTO;
import com.spartangym.notificaciones.dto.NotificacionDTO;
import com.spartangym.notificaciones.service.NotificacionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/notificaciones")
public class NotificacionController {

    private final NotificacionService service;

    public NotificacionController(NotificacionService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<NotificacionDTO>> listar() {
        List<NotificacionDTO> notificaciones = service.listar();

        if (notificaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(notificaciones);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotificacionDTO> buscarPorId(@PathVariable Integer id) {
        Optional<NotificacionDTO> notificacion = service.buscarPorId(id);

        if (notificacion.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(notificacion.get());
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<NotificacionDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<NotificacionDTO> notificaciones = service.buscarPorUsuario(usuarioId);

        if (notificaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(notificaciones);
    }

    @GetMapping("/usuario/{usuarioId}/estado/{estado}")
    public ResponseEntity<List<NotificacionDTO>> buscarPorUsuarioYEstado(
            @PathVariable Integer usuarioId,
            @PathVariable String estado
    ) {
        List<NotificacionDTO> notificaciones = service.buscarPorUsuarioYEstado(usuarioId, estado);

        if (notificaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(notificaciones);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<NotificacionDTO>> buscarPorEstado(@PathVariable String estado) {
        List<NotificacionDTO> notificaciones = service.buscarPorEstado(estado);

        if (notificaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(notificaciones);
    }

    @PostMapping
    public ResponseEntity<NotificacionDTO> crear(@Valid @RequestBody NotificacionCreateDTO dto) {
        NotificacionDTO nueva = service.crear(dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}/leer")
    public ResponseEntity<NotificacionDTO> marcarComoLeida(@PathVariable Integer id) {
        Optional<NotificacionDTO> notificacion = service.marcarComoLeida(id);

        if (notificacion.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(notificacion.get());
    }

    @PutMapping("/{id}/cancelar")
    public ResponseEntity<NotificacionDTO> cancelar(@PathVariable Integer id) {
        Optional<NotificacionDTO> notificacion = service.cancelar(id);

        if (notificacion.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(notificacion.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminar(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
