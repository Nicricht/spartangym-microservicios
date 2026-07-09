package com.spartangym.reservas.service;

import com.spartangym.reservas.client.ClaseClient;
import com.spartangym.reservas.client.NotificacionesClient;
import com.spartangym.reservas.client.PlanesClient;
import com.spartangym.reservas.dto.DisponibilidadClaseDTO;
import com.spartangym.reservas.dto.MembresiaVigenteDTO;
import com.spartangym.reservas.dto.NotificacionCreateDTO;
import com.spartangym.reservas.dto.ReservaCreateDTO;
import com.spartangym.reservas.dto.ReservaDTO;
import com.spartangym.reservas.model.Reserva;
import com.spartangym.reservas.repository.ReservaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {

    private static final Logger log = LoggerFactory.getLogger(ReservaService.class);

    private final ReservaRepository repository;
    private final PlanesClient planesClient;
    private final ClaseClient claseClient;
    private final NotificacionesClient notificacionesClient;

    public ReservaService(
            ReservaRepository repository,
            PlanesClient planesClient,
            ClaseClient claseClient,
            NotificacionesClient notificacionesClient
    ) {
        this.repository = repository;
        this.planesClient = planesClient;
        this.claseClient = claseClient;
        this.notificacionesClient = notificacionesClient;
    }

    public List<ReservaDTO> listar() {
        List<Reserva> reservas = repository.findAll();
        List<ReservaDTO> respuesta = new ArrayList<>();

        for (Reserva reserva : reservas) {
            respuesta.add(convertirADTO(reserva));
        }

        return respuesta;
    }

    public Optional<ReservaDTO> buscarPorId(Integer id) {
        Optional<Reserva> reserva = repository.findById(id);

        if (reserva.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirADTO(reserva.get()));
    }

    public List<ReservaDTO> buscarPorUsuario(Integer usuarioId) {
        List<Reserva> reservas = repository.findByUsuarioId(usuarioId);
        List<ReservaDTO> respuesta = new ArrayList<>();

        for (Reserva reserva : reservas) {
            respuesta.add(convertirADTO(reserva));
        }

        return respuesta;
    }

    public List<ReservaDTO> buscarPorClase(Integer claseId) {
        List<Reserva> reservas = repository.findByClaseId(claseId);
        List<ReservaDTO> respuesta = new ArrayList<>();

        for (Reserva reserva : reservas) {
            respuesta.add(convertirADTO(reserva));
        }

        return respuesta;
    }

    public ReservaDTO crear(ReservaCreateDTO dto) {
        log.info("RESERVA_CREATE_REQUEST usuarioId={} claseId={}", dto.getUsuarioId(), dto.getClaseId());
        validarMembresia(dto.getUsuarioId());
        validarDisponibilidadClase(dto.getClaseId());

        Reserva reserva = new Reserva();
        reserva.setUsuarioId(dto.getUsuarioId());
        reserva.setClaseId(dto.getClaseId());
        reserva.setFechaReserva(dto.getFechaReserva());
        reserva.setEstado("ACTIVA");
        reserva.setFechaCreacion(LocalDateTime.now());

        Reserva guardada = repository.save(reserva);
        log.info("RESERVA_CREATED reservaId={} usuarioId={} claseId={}", guardada.getId(), guardada.getUsuarioId(), guardada.getClaseId());

        enviarNotificacion(
                guardada.getUsuarioId(),
                "Reserva creada",
                "Tu reserva fue creada correctamente",
                "EMAIL"
        );

        return convertirADTO(guardada);
    }

    public Optional<ReservaDTO> cancelar(Integer id) {
        log.info("RESERVA_CANCEL_REQUEST reservaId={}", id);
        Optional<Reserva> reservaOpt = repository.findById(id);

        if (reservaOpt.isEmpty()) {
            return Optional.empty();
        }

        Reserva reserva = reservaOpt.get();
        reserva.setEstado("CANCELADA");

        Reserva actualizada = repository.save(reserva);
        log.info("RESERVA_CANCELLED reservaId={} usuarioId={}", actualizada.getId(), actualizada.getUsuarioId());

        enviarNotificacion(
                actualizada.getUsuarioId(),
                "Reserva cancelada",
                "Tu reserva fue cancelada correctamente",
                "EMAIL"
        );

        return Optional.of(convertirADTO(actualizada));
    }

    public boolean eliminar(Integer id) {
        Optional<Reserva> reserva = repository.findById(id);

        if (reserva.isEmpty()) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    private void validarMembresia(Integer usuarioId) {
        MembresiaVigenteDTO membresia;
        try {
            membresia = planesClient.buscarMembresiaVigente(usuarioId);
        } catch (RuntimeException ex) {
            log.warn("RESERVA_MEMBERSHIP_REMOTE_ERROR usuarioId={} message={}", usuarioId, ex.getMessage());
            throw new IllegalArgumentException("No se pudo validar la membresía del usuario");
        }

        if (membresia == null || membresia.getVigente() == null || !membresia.getVigente()) {
            log.warn("RESERVA_MEMBERSHIP_REJECTED usuarioId={}", usuarioId);
            throw new IllegalArgumentException("El usuario no tiene membresía vigente");
        }
    }

    private void validarDisponibilidadClase(Integer claseId) {
        DisponibilidadClaseDTO disponibilidad;
        try {
            disponibilidad = claseClient.obtenerDisponibilidad(claseId);
        } catch (RuntimeException ex) {
            log.warn("RESERVA_CLASS_REMOTE_ERROR claseId={} message={}", claseId, ex.getMessage());
            throw new IllegalArgumentException("No se pudo validar la disponibilidad de la clase");
        }

        if (disponibilidad == null || disponibilidad.getDisponible() == null || !disponibilidad.getDisponible()) {
            log.warn("RESERVA_CLASS_REJECTED claseId={}", claseId);
            throw new IllegalArgumentException("La clase no tiene cupos disponibles");
        }
    }

    private void enviarNotificacion(Integer usuarioId, String titulo, String mensaje, String canal) {
        try {
            NotificacionCreateDTO dto = new NotificacionCreateDTO(
                    usuarioId,
                    titulo,
                    mensaje,
                    canal
            );

            notificacionesClient.crear(dto);
            log.info("RESERVA_NOTIFICATION_SENT usuarioId={} canal={}", usuarioId, canal);

        } catch (Exception ex) {
            log.warn("RESERVA_NOTIFICATION_FAILED usuarioId={} canal={} message={}", usuarioId, canal, ex.getMessage());
        }
    }

    private ReservaDTO convertirADTO(Reserva reserva) {
        ReservaDTO dto = new ReservaDTO();
        dto.setId(reserva.getId());
        dto.setUsuarioId(reserva.getUsuarioId());
        dto.setClaseId(reserva.getClaseId());
        dto.setFechaReserva(reserva.getFechaReserva());
        dto.setEstado(reserva.getEstado());
        dto.setFechaCreacion(reserva.getFechaCreacion());

        return dto;
    }
}
