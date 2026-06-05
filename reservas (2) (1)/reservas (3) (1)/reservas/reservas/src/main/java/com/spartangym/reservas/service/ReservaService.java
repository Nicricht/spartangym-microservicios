package com.spartangym.reservas.service;

import com.spartangym.reservas.dto.DisponibilidadClaseDTO;
import com.spartangym.reservas.dto.MembresiaVigenteDTO;
import com.spartangym.reservas.dto.NotificacionCreateDTO;
import com.spartangym.reservas.dto.ReservaCreateDTO;
import com.spartangym.reservas.dto.ReservaDTO;
import com.spartangym.reservas.model.Reserva;
import com.spartangym.reservas.repository.ReservaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {

    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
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
        validarMembresia(dto.getUsuarioId());
        validarDisponibilidadClase(dto.getClaseId());

        Reserva reserva = new Reserva();
        reserva.setUsuarioId(dto.getUsuarioId());
        reserva.setClaseId(dto.getClaseId());
        reserva.setFechaReserva(dto.getFechaReserva());
        reserva.setEstado("ACTIVA");
        reserva.setFechaCreacion(LocalDateTime.now());

        Reserva guardada = repository.save(reserva);

        enviarNotificacion(
                guardada.getUsuarioId(),
                "Reserva creada",
                "Tu reserva fue creada correctamente",
                "EMAIL"
        );

        return convertirADTO(guardada);
    }

    public Optional<ReservaDTO> cancelar(Integer id) {
        Optional<Reserva> reservaOpt = repository.findById(id);

        if (reservaOpt.isEmpty()) {
            return Optional.empty();
        }

        Reserva reserva = reservaOpt.get();
        reserva.setEstado("CANCELADA");

        Reserva actualizada = repository.save(reserva);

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

    private void validarDisponibilidadClase(Integer claseId) {
        RestTemplate restTemplate = new RestTemplate();

        String url = "http://localhost:8081/api/v1/clases/"
                + claseId
                + "/disponibilidad";

        DisponibilidadClaseDTO disponibilidad =
                restTemplate.getForObject(url, DisponibilidadClaseDTO.class);

        if (disponibilidad == null || disponibilidad.getDisponible() == null || !disponibilidad.getDisponible()) {
            throw new IllegalArgumentException("La clase no tiene cupos disponibles");
        }
    }

    private void enviarNotificacion(Integer usuarioId, String titulo, String mensaje, String canal) {
        try {
            RestTemplate restTemplate = new RestTemplate();

            String url = "http://localhost:8082/api/v1/notificaciones";

            NotificacionCreateDTO dto = new NotificacionCreateDTO(
                    usuarioId,
                    titulo,
                    mensaje,
                    canal
            );

            restTemplate.postForObject(url, dto, Void.class);

        } catch (Exception ex) {
            System.out.println("No se pudo enviar la notificación: " + ex.getMessage());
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