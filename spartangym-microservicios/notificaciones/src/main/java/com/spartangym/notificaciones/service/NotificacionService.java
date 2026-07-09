package com.spartangym.notificaciones.service;

import com.spartangym.notificaciones.dto.NotificacionCreateDTO;
import com.spartangym.notificaciones.dto.NotificacionDTO;
import com.spartangym.notificaciones.model.Notificacion;
import com.spartangym.notificaciones.repository.NotificacionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class NotificacionService {

    private static final Logger log = LoggerFactory.getLogger(NotificacionService.class);

    private final NotificacionRepository repository;

    public NotificacionService(NotificacionRepository repository) {
        this.repository = repository;
    }

    public List<NotificacionDTO> listar() {
        List<Notificacion> notificaciones = repository.findAll();
        return convertirLista(notificaciones);
    }

    public Optional<NotificacionDTO> buscarPorId(Integer id) {
        Optional<Notificacion> notificacion = repository.findById(id);

        if (notificacion.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirADTO(notificacion.get()));
    }

    public List<NotificacionDTO> buscarPorUsuario(Integer usuarioId) {
        return convertirLista(repository.findByUsuarioId(usuarioId));
    }

    public List<NotificacionDTO> buscarPorUsuarioYEstado(Integer usuarioId, String estado) {
        return convertirLista(repository.findByUsuarioIdAndEstadoIgnoreCase(usuarioId, estado));
    }

    public List<NotificacionDTO> buscarPorEstado(String estado) {
        return convertirLista(repository.findByEstadoIgnoreCase(estado));
    }

    public NotificacionDTO crear(NotificacionCreateDTO dto) {
        String canal = dto.getCanal().toUpperCase();
        validarCanal(canal);

        Notificacion notificacion = new Notificacion();
        notificacion.setUsuarioId(dto.getUsuarioId());
        notificacion.setTitulo(dto.getTitulo());
        notificacion.setMensaje(dto.getMensaje());
        notificacion.setCanal(canal);
        notificacion.setEstado("PENDIENTE");
        notificacion.setFechaCreacion(LocalDateTime.now());
        notificacion.setFechaLectura(null);

        Notificacion guardada = repository.save(notificacion);
        log.info("NOTIFICACION_CREATED notificacionId={} usuarioId={} canal={}", guardada.getId(), guardada.getUsuarioId(), guardada.getCanal());
        return convertirADTO(guardada);
    }

    public Optional<NotificacionDTO> marcarComoLeida(Integer id) {
        Optional<Notificacion> notificacionOpt = repository.findById(id);

        if (notificacionOpt.isEmpty()) {
            return Optional.empty();
        }

        Notificacion notificacion = notificacionOpt.get();
        notificacion.setEstado("LEIDA");
        notificacion.setFechaLectura(LocalDateTime.now());

        return Optional.of(convertirADTO(repository.save(notificacion)));
    }

    public Optional<NotificacionDTO> cancelar(Integer id) {
        Optional<Notificacion> notificacionOpt = repository.findById(id);

        if (notificacionOpt.isEmpty()) {
            return Optional.empty();
        }

        Notificacion notificacion = notificacionOpt.get();
        notificacion.setEstado("CANCELADA");

        return Optional.of(convertirADTO(repository.save(notificacion)));
    }

    public boolean eliminar(Integer id) {
        Optional<Notificacion> notificacion = repository.findById(id);

        if (notificacion.isEmpty()) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    private void validarCanal(String canal) {
        if (!"EMAIL".equalsIgnoreCase(canal)
                && !"SMS".equalsIgnoreCase(canal)
                && !"APP".equalsIgnoreCase(canal)) {
            throw new IllegalArgumentException("El canal debe ser EMAIL, SMS o APP");
        }
    }

    private List<NotificacionDTO> convertirLista(List<Notificacion> notificaciones) {
        List<NotificacionDTO> respuesta = new ArrayList<>();

        for (Notificacion notificacion : notificaciones) {
            respuesta.add(convertirADTO(notificacion));
        }

        return respuesta;
    }

    private NotificacionDTO convertirADTO(Notificacion notificacion) {
        NotificacionDTO dto = new NotificacionDTO();
        dto.setId(notificacion.getId());
        dto.setUsuarioId(notificacion.getUsuarioId());
        dto.setTitulo(notificacion.getTitulo());
        dto.setMensaje(notificacion.getMensaje());
        dto.setCanal(notificacion.getCanal());
        dto.setEstado(notificacion.getEstado());
        dto.setFechaCreacion(notificacion.getFechaCreacion());
        dto.setFechaLectura(notificacion.getFechaLectura());

        return dto;
    }
}
