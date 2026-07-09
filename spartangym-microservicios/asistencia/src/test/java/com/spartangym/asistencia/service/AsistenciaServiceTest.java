package com.spartangym.asistencia.service;

import com.spartangym.asistencia.client.PlanesClient;
import com.spartangym.asistencia.client.ReservasClient;
import com.spartangym.asistencia.dto.AsistenciaCreateDTO;
import com.spartangym.asistencia.dto.MembresiaVigenteDTO;
import com.spartangym.asistencia.dto.ReservaDTO;
import com.spartangym.asistencia.model.Asistencia;
import com.spartangym.asistencia.repository.AsistenciaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AsistenciaServiceTest {

    @Mock
    private AsistenciaRepository repository;
    @Mock
    private PlanesClient planesClient;
    @Mock
    private ReservasClient reservasClient;
    @InjectMocks
    private AsistenciaService service;

    @Test
    void consultasCheckInYCheckOutFuncionan() {
        Asistencia asistencia = asistencia();
        when(repository.findAll()).thenReturn(List.of(asistencia));
        when(repository.findById(1)).thenReturn(Optional.of(asistencia));
        when(repository.findById(99)).thenReturn(Optional.empty());
        when(repository.findByUsuarioId(10)).thenReturn(List.of(asistencia));
        when(repository.findByFecha(asistencia.getFecha())).thenReturn(List.of(asistencia));
        when(repository.save(any(Asistencia.class))).thenAnswer(invocation -> {
            Asistencia guardada = invocation.getArgument(0);
            guardada.setId(1);
            return guardada;
        });
        MembresiaVigenteDTO membresia = new MembresiaVigenteDTO();
        membresia.setVigente(true);
        when(planesClient.buscarMembresiaVigente(10)).thenReturn(membresia);
        ReservaDTO reserva = new ReservaDTO();
        reserva.setUsuarioId(10);
        reserva.setEstado("ACTIVA");
        when(reservasClient.buscarPorId(5)).thenReturn(reserva);

        assertEquals(1, service.listar().size());
        assertTrue(service.buscarPorId(1).isPresent());
        assertTrue(service.buscarPorId(99).isEmpty());
        assertEquals(1, service.buscarPorUsuario(10).size());
        assertEquals(1, service.buscarPorFecha(asistencia.getFecha()).size());
        assertEquals("ABIERTA", service.checkIn(dto()).getEstado());
        assertEquals("CERRADA", service.checkOut(1).orElseThrow().getEstado());
        assertTrue(service.checkOut(99).isEmpty());
    }

    @Test
    void checkInControlaReglasYErroresRemotos() {
        AsistenciaCreateDTO dto = dto();
        MembresiaVigenteDTO noVigente = new MembresiaVigenteDTO();
        noVigente.setVigente(false);
        when(planesClient.buscarMembresiaVigente(10)).thenReturn(noVigente);
        assertThrows(IllegalArgumentException.class, () -> service.checkIn(dto));

        when(planesClient.buscarMembresiaVigente(10)).thenThrow(new RuntimeException("sin conexión"));
        assertThrows(IllegalArgumentException.class, () -> service.checkIn(dto));
    }

    private AsistenciaCreateDTO dto() {
        AsistenciaCreateDTO dto = new AsistenciaCreateDTO();
        dto.setUsuarioId(10);
        dto.setTipo("CLASE");
        dto.setReservaId(5);
        return dto;
    }

    private Asistencia asistencia() {
        return new Asistencia(1, 10, LocalDate.now(), LocalTime.now(), null, "GIMNASIO", null, "ABIERTA");
    }
}
