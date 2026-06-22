package com.spartangym.resenas.controller;

import com.spartangym.resenas.dto.ResenaCreateDTO;
import com.spartangym.resenas.dto.ResenaDTO;
import com.spartangym.resenas.dto.ResenaUpdateDTO;
import com.spartangym.resenas.service.ResenaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/resenas")
public class ResenaController {

    private final ResenaService service;

    public ResenaController(ResenaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ResenaDTO>> listar() {
        List<ResenaDTO> resenas = service.listar();

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResenaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<ResenaDTO> resena = service.buscarPorId(id);

        if (resena.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(resena.get());
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<ResenaDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<ResenaDTO> resenas = service.buscarPorUsuario(usuarioId);

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/clase/{claseId}")
    public ResponseEntity<List<ResenaDTO>> buscarPorClase(@PathVariable Integer claseId) {
        List<ResenaDTO> resenas = service.buscarPorClase(claseId);

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/profesor/{profesorId}")
    public ResponseEntity<List<ResenaDTO>> buscarPorProfesor(@PathVariable Integer profesorId) {
        List<ResenaDTO> resenas = service.buscarPorProfesor(profesorId);

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/tipo/{tipoResena}")
    public ResponseEntity<List<ResenaDTO>> buscarPorTipo(@PathVariable String tipoResena) {
        List<ResenaDTO> resenas = service.buscarPorTipo(tipoResena);

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ResenaDTO>> buscarPorEstado(@PathVariable String estado) {
        List<ResenaDTO> resenas = service.buscarPorEstado(estado);

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/usuario/{usuarioId}/estado/{estado}")
    public ResponseEntity<List<ResenaDTO>> buscarPorUsuarioYEstado(
            @PathVariable Integer usuarioId,
            @PathVariable String estado
    ) {
        List<ResenaDTO> resenas = service.buscarPorUsuarioYEstado(usuarioId, estado);

        if (resenas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resenas);
    }

    @PostMapping
    public ResponseEntity<ResenaDTO> crear(@Valid @RequestBody ResenaCreateDTO dto) {
        ResenaDTO nueva = service.crear(dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResenaDTO> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody ResenaUpdateDTO dto
    ) {
        Optional<ResenaDTO> resena = service.actualizar(id, dto);

        if (resena.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(resena.get());
    }

    @PutMapping("/{id}/publicar")
    public ResponseEntity<ResenaDTO> publicar(@PathVariable Integer id) {
        Optional<ResenaDTO> resena = service.publicar(id);

        if (resena.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(resena.get());
    }

    @PutMapping("/{id}/ocultar")
    public ResponseEntity<ResenaDTO> ocultar(@PathVariable Integer id) {
        Optional<ResenaDTO> resena = service.ocultar(id);

        if (resena.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(resena.get());
    }

    @PutMapping("/{id}/pendiente")
    public ResponseEntity<ResenaDTO> dejarPendiente(@PathVariable Integer id) {
        Optional<ResenaDTO> resena = service.dejarPendiente(id);

        if (resena.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(resena.get());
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