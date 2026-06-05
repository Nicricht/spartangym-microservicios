package com.spartangym.asistencia.service;

import com.spartangym.asistencia.dto.AsistenciaCreateDTO;
import com.spartangym.asistencia.dto.AsistenciaDTO;
import com.spartangym.asistencia.dto.MembresiaVigenteDTO;
import com.spartangym.asistencia.dto.ReservaDTO;
import com.spartangym.asistencia.model.Asistencia;
import com.spartangym.asistencia.repository.AsistenciaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AsistenciaService {

    private final AsistenciaRepository repository;

    public AsistenciaService(AsistenciaRepository repository) {
        this.repository = repository;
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

        return Optional.of(convertirADTO(actualizada));
    }

    private void validarMembresia(Integer usuarioId) {
        RestTemplate restTemplate = new RestTemplate();

        String url = "http://localhost:8084/api/v1/membresias/usuario/"
                + usuarioId
                + "/vigente";

        MembresiaVigenteDTO membresia =
                restTemplate.getForObject(url, MembresiaVigenteDTO.class);

        if (membresia == null || membresia.getVigente() == null || !membresia.getVigente()) {
            throw new IllegalArgumentException("El usuario no tiene membresía vigente");
        }
    }

    private void validarReserva(Integer usuarioId, Integer reservaId) {
        if (reservaId == null) {
            throw new IllegalArgumentException("Para asistencia de tipo CLASE se requiere reservaId");
        }

        RestTemplate restTemplate = new RestTemplate();

        String url = "http://localhost:8087/api/v1/reservas/" + reservaId;

        ReservaDTO reserva = restTemplate.getForObject(url, ReservaDTO.class);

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