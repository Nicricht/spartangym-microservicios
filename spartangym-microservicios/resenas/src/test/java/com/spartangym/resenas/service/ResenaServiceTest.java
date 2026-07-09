package com.spartangym.resenas.service;

import com.spartangym.resenas.client.ClaseClient;
import com.spartangym.resenas.client.UsuariosClient;
import com.spartangym.resenas.dto.ClaseDTO;
import com.spartangym.resenas.dto.ResenaCreateDTO;
import com.spartangym.resenas.dto.ResenaUpdateDTO;
import com.spartangym.resenas.dto.UsuarioDTO;
import com.spartangym.resenas.model.Resena;
import com.spartangym.resenas.repository.ResenaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ResenaServiceTest {

    @Mock
    private ResenaRepository repository;
    @Mock
    private UsuariosClient usuariosClient;
    @Mock
    private ClaseClient claseClient;
    @InjectMocks
    private ResenaService service;

    @Test
    void consultasCrudYEstadosFuncionan() {
        Resena resena = resena();
        when(repository.findAll()).thenReturn(List.of(resena));
        when(repository.findById(1)).thenReturn(Optional.of(resena));
        when(repository.findById(99)).thenReturn(Optional.empty());
        when(repository.findByUsuarioId(10)).thenReturn(List.of(resena));
        when(repository.findByClaseId(2)).thenReturn(List.of(resena));
        when(repository.findByProfesorId(3)).thenReturn(List.of(resena));
        when(repository.findByTipoResenaIgnoreCase("CLASE")).thenReturn(List.of(resena));
        when(repository.findByEstadoIgnoreCase("PENDIENTE")).thenReturn(List.of(resena));
        when(repository.findByUsuarioIdAndEstadoIgnoreCase(10, "PENDIENTE")).thenReturn(List.of(resena));
        when(repository.save(any(Resena.class))).thenAnswer(invocation -> {
            Resena guardada = invocation.getArgument(0);
            guardada.setId(1);
            return guardada;
        });
        when(usuariosClient.buscarPorId(10)).thenReturn(usuario(10, "SOCIO"));
        when(claseClient.buscarPorId(2)).thenReturn(new ClaseDTO());

        assertEquals(1, service.listar().size());
        assertTrue(service.buscarPorId(1).isPresent());
        assertEquals(1, service.buscarPorUsuario(10).size());
        assertEquals(1, service.buscarPorClase(2).size());
        assertEquals(1, service.buscarPorProfesor(3).size());
        assertEquals(1, service.buscarPorTipo("CLASE").size());
        assertEquals(1, service.buscarPorEstado("PENDIENTE").size());
        assertEquals(1, service.buscarPorUsuarioYEstado(10, "PENDIENTE").size());
        assertEquals("PENDIENTE", service.crear(crearDto()).getEstado());

        ResenaUpdateDTO update = new ResenaUpdateDTO();
        update.setCalificacion(4);
        update.setComentario("Muy buena");
        assertEquals(4, service.actualizar(1, update).orElseThrow().getCalificacion());
        assertEquals("PUBLICADA", service.publicar(1).orElseThrow().getEstado());
        assertEquals("OCULTA", service.ocultar(1).orElseThrow().getEstado());
        assertEquals("PENDIENTE", service.dejarPendiente(1).orElseThrow().getEstado());
        assertTrue(service.actualizar(99, update).isEmpty());
        assertTrue(service.eliminar(1));
        assertFalse(service.eliminar(99));
        verify(repository).deleteById(1);
    }

    @Test
    void crearControlaTipoRolYErroresRemotos() {
        ResenaCreateDTO dto = crearDto();
        when(usuariosClient.buscarPorId(10)).thenReturn(usuario(10, "ADMIN"));
        assertThrows(IllegalArgumentException.class, () -> service.crear(dto));

        when(usuariosClient.buscarPorId(10)).thenThrow(new RuntimeException("sin conexión"));
        assertThrows(IllegalArgumentException.class, () -> service.crear(dto));
    }

    private UsuarioDTO usuario(Integer id, String rol) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(id);
        dto.setRol(rol);
        dto.setEstado("ACTIVO");
        return dto;
    }

    private ResenaCreateDTO crearDto() {
        ResenaCreateDTO dto = new ResenaCreateDTO();
        dto.setUsuarioId(10);
        dto.setClaseId(2);
        dto.setTipoResena("CLASE");
        dto.setCalificacion(5);
        dto.setComentario("Excelente");
        return dto;
    }

    private Resena resena() {
        return new Resena(1, 10, 2, 3, "CLASE", 5, "Excelente", "PENDIENTE", LocalDateTime.now(), null);
    }
}
