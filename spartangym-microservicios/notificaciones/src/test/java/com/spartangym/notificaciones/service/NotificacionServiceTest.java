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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
}
