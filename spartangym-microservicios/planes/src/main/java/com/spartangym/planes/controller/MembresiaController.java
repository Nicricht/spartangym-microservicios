package com.spartangym.planes.controller;

import com.spartangym.planes.dto.MembresiaCreateDTO;
import com.spartangym.planes.dto.MembresiaDTO;
import com.spartangym.planes.dto.MembresiaVigenteDTO;
import com.spartangym.planes.service.PlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Membresias", description = "Endpoints para administrar membresias de usuarios")
@RestController
@RequestMapping("/api/v1/membresias")
public class MembresiaController {

    private final PlanService service;

    public MembresiaController(PlanService service) {
        this.service = service;
    }

    @Operation(summary = "Listar membresias", description = "Obtiene todas las membresias registradas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Membresias encontradas"),
            @ApiResponse(responseCode = "204", description = "No existen membresias")
    })
    @GetMapping
    public ResponseEntity<List<MembresiaDTO>> listar() {
        List<MembresiaDTO> membresias = service.listarMembresias();
        if (membresias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(membresias);
    }

    @Operation(summary = "Buscar membresia por ID", description = "Busca una membresia especifica por su identificador")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Membresia encontrada"),
            @ApiResponse(responseCode = "404", description = "Membresia no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<MembresiaDTO> buscarPorId(@PathVariable Integer id) {
        Optional<MembresiaDTO> membresia = service.buscarMembresiaPorId(id);
        if (membresia.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(membresia.get());
    }

    @Operation(summary = "Crear membresia", description = "Crea una membresia para un usuario y un plan")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Membresia creada"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos")
    })
    @PostMapping
    public ResponseEntity<MembresiaDTO> crear(@Valid @RequestBody MembresiaCreateDTO dto) {
        MembresiaDTO nueva = service.crearMembresia(dto);
        return ResponseEntity.status(201).body(nueva);
    }

    @Operation(summary = "Buscar membresias por usuario", description = "Lista las membresias asociadas a un usuario")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Membresias encontradas"),
            @ApiResponse(responseCode = "204", description = "El usuario no tiene membresias")
    })
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<MembresiaDTO>> buscarPorUsuario(@PathVariable Integer usuarioId) {
        List<MembresiaDTO> membresias = service.buscarMembresiasPorUsuario(usuarioId);
        if (membresias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(membresias);
    }

    @Operation(summary = "Buscar membresias por plan", description = "Lista las membresias asociadas a un plan")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Membresias encontradas"),
            @ApiResponse(responseCode = "204", description = "No hay membresias para ese plan")
    })
    @GetMapping("/plan/{planId}")
    public ResponseEntity<List<MembresiaDTO>> buscarPorPlan(@PathVariable Integer planId) {
        List<MembresiaDTO> membresias = service.buscarMembresiasPorPlan(planId);
        if (membresias.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(membresias);
    }

    @Operation(summary = "Validar membresia vigente", description = "Indica si un usuario tiene membresia activa y vigente")
    @ApiResponse(responseCode = "200", description = "Resultado de vigencia obtenido")
    @GetMapping("/usuario/{usuarioId}/vigente")
    public ResponseEntity<MembresiaVigenteDTO> buscarVigente(@PathVariable Integer usuarioId) {
        MembresiaVigenteDTO membresia = service.buscarMembresiaVigente(usuarioId);
        return ResponseEntity.ok(membresia);
    }

    @Operation(summary = "Activar membresia", description = "Cambia el estado de una membresia a ACTIVA")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Membresia activada"),
            @ApiResponse(responseCode = "404", description = "Membresia no encontrada")
    })
    @PutMapping("/{id}/activar")
    public ResponseEntity<MembresiaDTO> activar(@PathVariable Integer id) {
        Optional<MembresiaDTO> membresia = service.activarMembresia(id);
        if (membresia.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(membresia.get());
    }

    @Operation(summary = "Desactivar membresia", description = "Cambia el estado de una membresia a INACTIVA")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Membresia desactivada"),
            @ApiResponse(responseCode = "404", description = "Membresia no encontrada")
    })
    @PutMapping("/{id}/desactivar")
    public ResponseEntity<MembresiaDTO> desactivar(@PathVariable Integer id) {
        Optional<MembresiaDTO> membresia = service.desactivarMembresia(id);
        if (membresia.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(membresia.get());
    }
}
