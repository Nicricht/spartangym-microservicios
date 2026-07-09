package com.spartangym.autentificacion.service;

import com.spartangym.autentificacion.dto.CambioRolDTO;
import com.spartangym.autentificacion.dto.UsuarioUpdateDTO;
import com.spartangym.autentificacion.model.Rol;
import com.spartangym.autentificacion.model.Usuario;
import com.spartangym.autentificacion.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository repository;
    @InjectMocks
    private UsuarioService service;

    @Test
    void consultasYActualizacionesCubrenElFlujoDeUsuario() {
        Usuario usuario = usuario();
        when(repository.findAll()).thenReturn(List.of(usuario));
        when(repository.findById(1)).thenReturn(Optional.of(usuario));
        when(repository.findById(99)).thenReturn(Optional.empty());
        when(repository.findByEmailIgnoreCase("ana@correo.cl")).thenReturn(Optional.of(usuario));
        when(repository.findByRol(Rol.SOCIO)).thenReturn(List.of(usuario));
        when(repository.findByEstadoIgnoreCase("ACTIVO")).thenReturn(List.of(usuario));
        when(repository.save(any(Usuario.class))).thenAnswer(invocation -> invocation.getArgument(0));

        assertEquals(1, service.listar().size());
        assertTrue(service.buscarPorId(1).isPresent());
        assertTrue(service.buscarResumenPorId(1).isPresent());
        assertTrue(service.buscarPorId(99).isEmpty());
        assertTrue(service.buscarPorEmail("ana@correo.cl").isPresent());
        assertEquals(1, service.buscarPorRol(Rol.SOCIO).size());
        assertEquals(1, service.buscarPorEstado("ACTIVO").size());

        UsuarioUpdateDTO update = new UsuarioUpdateDTO();
        update.setNombre("Ana Actualizada");
        update.setEmail("ana2@correo.cl");
        assertEquals("Ana Actualizada", service.actualizar(1, update).orElseThrow().getNombre());
        assertTrue(service.actualizar(99, update).isEmpty());

        CambioRolDTO cambio = new CambioRolDTO();
        cambio.setRol(Rol.PROFESOR);
        assertEquals(Rol.PROFESOR, service.cambiarRol(1, cambio).orElseThrow().getRol());
        assertEquals("INACTIVO", service.desactivar(1).orElseThrow().getEstado());
        assertEquals("ACTIVO", service.activar(1).orElseThrow().getEstado());
    }

    private Usuario usuario() {
        return new Usuario(1, "Ana", "ana@correo.cl", "HASH", Rol.SOCIO, "ACTIVO", LocalDateTime.now());
    }
}
