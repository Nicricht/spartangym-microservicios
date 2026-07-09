package com.spartangym.reservas.service;

import com.spartangym.reservas.client.ClaseClient;
import com.spartangym.reservas.client.NotificacionesClient;
import com.spartangym.reservas.client.PlanesClient;
import com.spartangym.reservas.dto.DisponibilidadClaseDTO;
import com.spartangym.reservas.dto.MembresiaVigenteDTO;
import com.spartangym.reservas.dto.ReservaCreateDTO;
import com.spartangym.reservas.model.Reserva;
import com.spartangym.reservas.repository.ReservaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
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
class ReservaServiceTest {

    @Mock
    private ReservaRepository repository;
    @Mock
    private PlanesClient planesClient;
    @Mock
    private ClaseClient claseClient;
    @Mock
    private NotificacionesClient notificacionesClient;
    @InjectMocks
    private ReservaService service;

    @Test
    void consultasCreacionCancelacionYEliminacionFuncionan() {
        Reserva reserva = reserva();
        when(repository.findAll()).thenReturn(List.of(reserva));
        when(repository.findById(1)).thenReturn(Optional.of(reserva));
        when(repository.findById(99)).thenReturn(Optional.empty());
        when(repository.findByUsuarioId(10)).thenReturn(List.of(reserva));
        when(repository.findByClaseId(2)).thenReturn(List.of(reserva));
        when(repository.save(any(Reserva.class))).thenAnswer(invocation -> {
            Reserva guardada = invocation.getArgument(0);
            guardada.setId(1);
            return guardada;
        });
        MembresiaVigenteDTO membresia = new MembresiaVigenteDTO();
        membresia.setVigente(true);
        when(planesClient.buscarMembresiaVigente(10)).thenReturn(membresia);
        DisponibilidadClaseDTO disponibilidad = new DisponibilidadClaseDTO();
        disponibilidad.setDisponible(true);
        when(claseClient.obtenerDisponibilidad(2)).thenReturn(disponibilidad);

        assertEquals(1, service.listar().size());
        assertTrue(service.buscarPorId(1).isPresent());
        assertTrue(service.buscarPorId(99).isEmpty());
        assertEquals(1, service.buscarPorUsuario(10).size());
        assertEquals(1, service.buscarPorClase(2).size());
        assertEquals("ACTIVA", service.crear(dto()).getEstado());
        reserva.setEstado("ACTIVA");
        assertEquals("CANCELADA", service.cancelar(1).orElseThrow().getEstado());
        assertTrue(service.cancelar(99).isEmpty());
        assertTrue(service.eliminar(1));
        assertFalse(service.eliminar(99));
        verify(repository).deleteById(1);
    }

    @Test
    void crearControlaMembresiaDisponibilidadYDuplicados() {
        MembresiaVigenteDTO noVigente = new MembresiaVigenteDTO();
        noVigente.setVigente(false);
        when(planesClient.buscarMembresiaVigente(10)).thenReturn(noVigente);
        assertThrows(IllegalArgumentException.class, () -> service.crear(dto()));

        when(planesClient.buscarMembresiaVigente(10)).thenThrow(new RuntimeException("sin conexión"));
        assertThrows(IllegalArgumentException.class, () -> service.crear(dto()));
    }

    private ReservaCreateDTO dto() {
        ReservaCreateDTO dto = new ReservaCreateDTO();
        dto.setUsuarioId(10);
        dto.setClaseId(2);
        dto.setFechaReserva(LocalDate.now().plusDays(1));
        return dto;
    }

    private Reserva reserva() {
        return new Reserva(1, 10, 2, LocalDate.now().plusDays(1), "ACTIVA", LocalDateTime.now());
    }
}
