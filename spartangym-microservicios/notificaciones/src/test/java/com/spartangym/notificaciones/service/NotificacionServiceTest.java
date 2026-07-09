package com.spartangym.notificaciones.service;

import com.spartangym.notificaciones.dto.NotificacionCreateDTO;
import com.spartangym.notificaciones.dto.NotificacionDTO;
import com.spartangym.notificaciones.model.Notificacion;
import com.spartangym.notificaciones.repository.NotificacionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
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
class NotificacionServiceTest {

    @Mock
    private NotificacionRepository repository;

    @InjectMocks
    private NotificacionService service;

    @Test
    void crearGuardaNotificacionPendienteConCanalEnMayusculas() {
        when(repository.save(any(Notificacion.class))).thenAnswer(invocation -> {
            Notificacion notificacion = invocation.getArgument(0);
            notificacion.setId(1);
            return notificacion;
        });

        NotificacionCreateDTO dto = new NotificacionCreateDTO(
                10,
                "Pago registrado",
                "Tu pago fue registrado correctamente",
                "email"
        );

        NotificacionDTO resultado = service.crear(dto);

        assertEquals(1, resultado.getId());
        assertEquals("EMAIL", resultado.getCanal());
        assertEquals("PENDIENTE", resultado.getEstado());

        ArgumentCaptor<Notificacion> captor = ArgumentCaptor.forClass(Notificacion.class);
        verify(repository).save(captor.capture());
        assertEquals(10, captor.getValue().getUsuarioId());
    }

    @Test
    void crearRechazaCanalNoPermitido() {
        NotificacionCreateDTO dto = new NotificacionCreateDTO(
                10,
                "Titulo",
                "Mensaje",
                "WHATSAPP"
        );

        assertThrows(IllegalArgumentException.class, () -> service.crear(dto));
    }

    @Test
    void consultasConviertenEntidadesADto() {
        Notificacion notificacion = notificacion(1, "PENDIENTE");
        when(repository.findAll()).thenReturn(List.of(notificacion));
        when(repository.findById(1)).thenReturn(Optional.of(notificacion));
        when(repository.findById(99)).thenReturn(Optional.empty());
        when(repository.findByUsuarioId(10)).thenReturn(List.of(notificacion));
        when(repository.findByUsuarioIdAndEstadoIgnoreCase(10, "PENDIENTE")).thenReturn(List.of(notificacion));
        when(repository.findByEstadoIgnoreCase("PENDIENTE")).thenReturn(List.of(notificacion));

        assertEquals(1, service.listar().size());
        assertTrue(service.buscarPorId(1).isPresent());
        assertTrue(service.buscarPorId(99).isEmpty());
        assertEquals(1, service.buscarPorUsuario(10).size());
        assertEquals(1, service.buscarPorUsuarioYEstado(10, "PENDIENTE").size());
        assertEquals(1, service.buscarPorEstado("PENDIENTE").size());
    }

    @Test
    void cambiosDeEstadoYEliminacionFuncionan() {
        Notificacion pendiente = notificacion(1, "PENDIENTE");
        when(repository.findById(1)).thenReturn(Optional.of(pendiente));
        when(repository.findById(99)).thenReturn(Optional.empty());
        when(repository.save(any(Notificacion.class))).thenAnswer(invocation -> invocation.getArgument(0));
        assertEquals("LEIDA", service.marcarComoLeida(1).orElseThrow().getEstado());
        pendiente.setEstado("PENDIENTE");
        assertEquals("CANCELADA", service.cancelar(1).orElseThrow().getEstado());
        assertTrue(service.marcarComoLeida(99).isEmpty());
        assertTrue(service.cancelar(99).isEmpty());
        assertTrue(service.eliminar(1));
        assertFalse(service.eliminar(99));
        verify(repository).deleteById(1);
    }

    private Notificacion notificacion(Integer id, String estado) {
        Notificacion notificacion = new Notificacion();
        notificacion.setId(id);
        notificacion.setUsuarioId(10);
        notificacion.setTitulo("Aviso");
        notificacion.setMensaje("Mensaje");
        notificacion.setCanal("EMAIL");
        notificacion.setEstado(estado);
        notificacion.setFechaCreacion(LocalDateTime.now());
        return notificacion;
    }
}
