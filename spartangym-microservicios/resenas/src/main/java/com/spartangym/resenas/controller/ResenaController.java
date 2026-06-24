package com.spartangym.resenas.controller;

import com.spartangym.resenas.dto.ResenaCreateDTO;
import com.spartangym.resenas.dto.ResenaDTO;
import com.spartangym.resenas.dto.ResenaUpdateDTO;
import com.spartangym.resenas.service.ResenaService;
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
@RequestMapping("/api/v1/resenas")
@Tag(name = "Resenas", description = "Gestion de resenas de clases y profesores")
public class ResenaController {

    private final ResenaService service;

    public ResenaController(ResenaService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar resenas", description = "Obtiene todas las resenas registradas.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resenas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen resenas registradas")
    })
    public ResponseEntity<List<ResenaDTO>> listar() {
        List<ResenaDTO> resenas = service.listar();

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar resena por ID", description = "Obtiene una resena por su identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resena encontrada"),
            @ApiResponse(responseCode = "404", description = "Resena no encontrada")
    })
    public ResponseEntity<ResenaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<ResenaDTO> resena = service.buscarPorId(id);

        if (resena.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(resena.get());
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Buscar resenas por usuario", description = "Lista resenas hechas por un usuario.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resenas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen resenas para el usuario")
    })
    public ResponseEntity<List<ResenaDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<ResenaDTO> resenas = service.buscarPorUsuario(usuarioId);

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/clase/{claseId}")
    @Operation(summary = "Buscar resenas por clase", description = "Lista resenas asociadas a una clase.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resenas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen resenas para la clase")
    })
    public ResponseEntity<List<ResenaDTO>> buscarPorClase(@PathVariable Integer claseId) {
        List<ResenaDTO> resenas = service.buscarPorClase(claseId);

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/profesor/{profesorId}")
    @Operation(summary = "Buscar resenas por profesor", description = "Lista resenas asociadas a un profesor.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resenas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen resenas para el profesor")
    })
    public ResponseEntity<List<ResenaDTO>> buscarPorProfesor(@PathVariable Integer profesorId) {
        List<ResenaDTO> resenas = service.buscarPorProfesor(profesorId);

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/tipo/{tipoResena}")
    @Operation(summary = "Buscar resenas por tipo", description = "Filtra resenas por tipo.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resenas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen resenas con ese tipo")
    })
    public ResponseEntity<List<ResenaDTO>> buscarPorTipo(@PathVariable String tipoResena) {
        List<ResenaDTO> resenas = service.buscarPorTipo(tipoResena);

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Buscar resenas por estado", description = "Filtra resenas por estado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resenas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen resenas con ese estado")
    })
    public ResponseEntity<List<ResenaDTO>> buscarPorEstado(@PathVariable String estado) {
        List<ResenaDTO> resenas = service.buscarPorEstado(estado);

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/usuario/{usuarioId}/estado/{estado}")
    @Operation(summary = "Buscar resenas por usuario y estado", description = "Filtra resenas de un usuario por estado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resenas encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen resenas con ese filtro")
    })
    public ResponseEntity<List<ResenaDTO>> buscarPorUsuarioYEstado(@PathVariable Integer usuarioId, @PathVariable String estado) {
        List<ResenaDTO> resenas = service.buscarPorUsuarioYEstado(usuarioId, estado);

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @PostMapping
    @Operation(summary = "Crear resena", description = "Registra una nueva resena.")
    @ApiResponse(responseCode = "201", description = "Resena creada correctamente")
    public ResponseEntity<ResenaDTO> crear(@Valid @RequestBody ResenaCreateDTO dto) {
        ResenaDTO nueva = service.crear(dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar resena", description = "Actualiza una resena existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resena actualizada"),
            @ApiResponse(responseCode = "404", description = "Resena no encontrada")
    })
    public ResponseEntity<ResenaDTO> actualizar(@PathVariable Integer id, @Valid @RequestBody ResenaUpdateDTO dto) {
        Optional<ResenaDTO> resena = service.actualizar(id, dto);

        if (resena.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(resena.get());
    }

    @PutMapping("/{id}/publicar")
    @Operation(summary = "Publicar resena", description = "Cambia una resena al estado publicada.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resena publicada"),
            @ApiResponse(responseCode = "404", description = "Resena no encontrada")
    })
    public ResponseEntity<ResenaDTO> publicar(@PathVariable Integer id) {
        Optional<ResenaDTO> resena = service.publicar(id);

        if (resena.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(resena.get());
    }

    @PutMapping("/{id}/ocultar")
    @Operation(summary = "Ocultar resena", description = "Cambia una resena al estado oculta.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resena ocultada"),
            @ApiResponse(responseCode = "404", description = "Resena no encontrada")
    })
    public ResponseEntity<ResenaDTO> ocultar(@PathVariable Integer id) {
        Optional<ResenaDTO> resena = service.ocultar(id);

        if (resena.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(resena.get());
    }

    @PutMapping("/{id}/pendiente")
    @Operation(summary = "Dejar resena pendiente", description = "Cambia una resena al estado pendiente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Resena marcada como pendiente"),
            @ApiResponse(responseCode = "404", description = "Resena no encontrada")
    })
    public ResponseEntity<ResenaDTO> dejarPendiente(@PathVariable Integer id) {
        Optional<ResenaDTO> resena = service.dejarPendiente(id);

        if (resena.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(resena.get());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar resena", description = "Elimina una resena por su ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Resena eliminada"),
            @ApiResponse(responseCode = "404", description = "Resena no encontrada")
    })
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        boolean eliminado = service.eliminar(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
