package com.spartangym.notificaciones.controller;

import com.spartangym.notificaciones.dto.NotificacionCreateDTO;
import com.spartangym.notificaciones.dto.NotificacionDTO;
import com.spartangym.notificaciones.service.NotificacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/notificaciones")
@Tag(name = "Notificaciones", description = "Gestion de notificaciones enviadas a usuarios")
public class NotificacionController {

    private final NotificacionService service;

    public NotificacionController(NotificacionService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar notificaciones", description = "Obtiene todas las notificaciones registradas.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Notificaciones encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen notificaciones registradas")
    })
    public ResponseEntity<List<NotificacionDTO>> listar() {
        List<NotificacionDTO> notificaciones = service.listar();

        if (notificaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(notificaciones);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar notificacion por ID", description = "Obtiene una notificacion por su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Notificacion encontrada"),
            @ApiResponse(responseCode = "404", description = "Notificacion no encontrada")
    })
    public ResponseEntity<NotificacionDTO> buscarPorId(@PathVariable Integer id) {
        Optional<NotificacionDTO> notificacion = service.buscarPorId(id);

        if (notificacion.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(notificacion.get());
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Buscar notificaciones por usuario", description = "Lista notificaciones asociadas a un usuario.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Notificaciones encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen notificaciones para el usuario")
    })
    public ResponseEntity<List<NotificacionDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<NotificacionDTO> notificaciones = service.buscarPorUsuario(usuarioId);

        if (notificaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(notificaciones);
    }

    @GetMapping("/usuario/{usuarioId}/estado/{estado}")
    @Operation(summary = "Buscar notificaciones por usuario y estado", description = "Filtra notificaciones de un usuario por estado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Notificaciones encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen notificaciones con ese filtro")
    })
    public ResponseEntity<List<NotificacionDTO>> buscarPorUsuarioYEstado(@PathVariable Integer usuarioId, @PathVariable String estado) {
        List<NotificacionDTO> notificaciones = service.buscarPorUsuarioYEstado(usuarioId, estado);

        if (notificaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(notificaciones);
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Buscar notificaciones por estado", description = "Filtra notificaciones por estado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Notificaciones encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen notificaciones con ese estado")
    })
    public ResponseEntity<List<NotificacionDTO>> buscarPorEstado(@PathVariable String estado) {
        List<NotificacionDTO> notificaciones = service.buscarPorEstado(estado);

        if (notificaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(notificaciones);
    }

    @PostMapping
    @Operation(summary = "Crear notificacion", description = "Registra una nueva notificacion.")
    @ApiResponse(responseCode = "201", description = "Notificacion creada correctamente")
    public ResponseEntity<NotificacionDTO> crear(@Valid @RequestBody NotificacionCreateDTO dto) {
        NotificacionDTO nueva = service.crear(dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}/leer")
    @Operation(summary = "Marcar como leida", description = "Cambia una notificacion al estado leida.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Notificacion marcada como leida"),
            @ApiResponse(responseCode = "404", description = "Notificacion no encontrada")
    })
    public ResponseEntity<NotificacionDTO> marcarComoLeida(@PathVariable Integer id) {
        Optional<NotificacionDTO> notificacion = service.marcarComoLeida(id);

        if (notificacion.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(notificacion.get());
    }

    @PutMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar notificacion", description = "Cancela una notificacion registrada.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Notificacion cancelada"),
            @ApiResponse(responseCode = "404", description = "Notificacion no encontrada")
    })
    public ResponseEntity<NotificacionDTO> cancelar(@PathVariable Integer id) {
        Optional<NotificacionDTO> notificacion = service.cancelar(id);

        if (notificacion.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(notificacion.get());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar notificacion", description = "Elimina una notificacion por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Notificacion eliminada"),
            @ApiResponse(responseCode = "404", description = "Notificacion no encontrada")
    })
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminar(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
