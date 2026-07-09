package com.spartangym.asistencia.service;

import com.spartangym.asistencia.client.PlanesClient;
import com.spartangym.asistencia.client.ReservasClient;
import com.spartangym.asistencia.dto.AsistenciaCreateDTO;
import com.spartangym.asistencia.dto.AsistenciaDTO;
import com.spartangym.asistencia.dto.MembresiaVigenteDTO;
import com.spartangym.asistencia.dto.ReservaDTO;
import com.spartangym.asistencia.model.Asistencia;
import com.spartangym.asistencia.repository.AsistenciaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AsistenciaService {

    private static final Logger log = LoggerFactory.getLogger(AsistenciaService.class);

    private final AsistenciaRepository repository;
    private final PlanesClient planesClient;
    private final ReservasClient reservasClient;

    public AsistenciaService(
            AsistenciaRepository repository,
            PlanesClient planesClient,
            ReservasClient reservasClient
    ) {
        this.repository = repository;
        this.planesClient = planesClient;
        this.reservasClient = reservasClient;
    }

    public List<AsistenciaDTO> listar() {
        List<Asistencia> asistencias = repository.findAll();
        List<AsistenciaDTO> respuesta = new ArrayList<>();

        for (Asistencia asistencia : asistencias) {
            respuesta.add(convertirADTO(asistencia));
        }

        return respuesta;
    }

    public Optional<AsistenciaDTO> buscarPorId(Integer id) {
        Optional<Asistencia> asistencia = repository.findById(id);

        if (asistencia.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirADTO(asistencia.get()));
    }

    public List<AsistenciaDTO> buscarPorUsuario(Integer usuarioId) {
        List<Asistencia> asistencias = repository.findByUsuarioId(usuarioId);
        List<AsistenciaDTO> respuesta = new ArrayList<>();

        for (Asistencia asistencia : asistencias) {
            respuesta.add(convertirADTO(asistencia));
        }

        return respuesta;
    }

    public List<AsistenciaDTO> buscarPorFecha(LocalDate fecha) {
        List<Asistencia> asistencias = repository.findByFecha(fecha);
        List<AsistenciaDTO> respuesta = new ArrayList<>();

        for (Asistencia asistencia : asistencias) {
            respuesta.add(convertirADTO(asistencia));
        }

        return respuesta;
    }

    public AsistenciaDTO checkIn(AsistenciaCreateDTO dto) {
        log.info("ASISTENCIA_CHECKIN_REQUEST usuarioId={} tipo={}", dto.getUsuarioId(), dto.getTipo());
        validarMembresia(dto.getUsuarioId());

        if ("CLASE".equalsIgnoreCase(dto.getTipo())) {
            validarReserva(dto.getUsuarioId(), dto.getReservaId());
        }

        Asistencia asistencia = new Asistencia();
        asistencia.setUsuarioId(dto.getUsuarioId());
        asistencia.setTipo(dto.getTipo().toUpperCase());
        asistencia.setReservaId(dto.getReservaId());
        asistencia.setFecha(LocalDate.now());
        asistencia.setHoraEntrada(LocalTime.now());
        asistencia.setEstado("ABIERTA");

        Asistencia guardada = repository.save(asistencia);

        log.info("ASISTENCIA_CHECKIN_CREATED asistenciaId={} usuarioId={}", guardada.getId(), guardada.getUsuarioId());
        return convertirADTO(guardada);
    }

    public Optional<AsistenciaDTO> checkOut(Integer id) {
        Optional<Asistencia> asistenciaOpt = repository.findById(id);

        if (asistenciaOpt.isEmpty()) {
            return Optional.empty();
        }

        Asistencia asistencia = asistenciaOpt.get();
        asistencia.setHoraSalida(LocalTime.now());
        asistencia.setEstado("CERRADA");

        Asistencia actualizada = repository.save(asistencia);

        log.info("ASISTENCIA_CHECKOUT_COMPLETED asistenciaId={}", actualizada.getId());
        return Optional.of(convertirADTO(actualizada));
    }

    private void validarMembresia(Integer usuarioId) {
        MembresiaVigenteDTO membresia;
        try {
            membresia = planesClient.buscarMembresiaVigente(usuarioId);
        } catch (RuntimeException ex) {
            log.warn("ASISTENCIA_MEMBERSHIP_REMOTE_ERROR usuarioId={} message={}", usuarioId, ex.getMessage());
            throw new IllegalArgumentException("No se pudo validar la membresía del usuario");
        }

        if (membresia == null || membresia.getVigente() == null || !membresia.getVigente()) {
            throw new IllegalArgumentException("El usuario no tiene membresía vigente");
        }
    }

    private void validarReserva(Integer usuarioId, Integer reservaId) {
        if (reservaId == null) {
            throw new IllegalArgumentException("Para asistencia de tipo CLASE se requiere reservaId");
        }

        ReservaDTO reserva;
        try {
            reserva = reservasClient.buscarPorId(reservaId);
        } catch (RuntimeException ex) {
            log.warn("ASISTENCIA_RESERVATION_REMOTE_ERROR reservaId={} message={}", reservaId, ex.getMessage());
            throw new IllegalArgumentException("No se pudo validar la reserva indicada");
        }

        if (reserva == null) {
            throw new IllegalArgumentException("La reserva indicada no existe");
        }

        if (!usuarioId.equals(reserva.getUsuarioId())) {
            throw new IllegalArgumentException("La reserva no pertenece al usuario indicado");
        }

        if (!"ACTIVA".equalsIgnoreCase(reserva.getEstado())) {
            throw new IllegalArgumentException("La reserva no está activa");
        }
    }

    private AsistenciaDTO convertirADTO(Asistencia asistencia) {
        AsistenciaDTO dto = new AsistenciaDTO();
        dto.setId(asistencia.getId());
        dto.setUsuarioId(asistencia.getUsuarioId());
        dto.setFecha(asistencia.getFecha());
        dto.setHoraEntrada(asistencia.getHoraEntrada());
        dto.setHoraSalida(asistencia.getHoraSalida());
        dto.setTipo(asistencia.getTipo());
        dto.setReservaId(asistencia.getReservaId());
        dto.setEstado(asistencia.getEstado());

        return dto;
    }
}
