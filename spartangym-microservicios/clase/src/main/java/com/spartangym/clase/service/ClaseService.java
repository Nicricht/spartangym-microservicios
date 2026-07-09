package com.spartangym.clase.service;

import com.spartangym.clase.dto.ClaseCreateDTO;
import com.spartangym.clase.dto.ClaseDTO;
import com.spartangym.clase.dto.DisponibilidadClaseDTO;
import com.spartangym.clase.dto.HorarioClaseCreateDTO;
import com.spartangym.clase.dto.HorarioClaseDTO;
import com.spartangym.clase.model.Clase;
import com.spartangym.clase.model.HorarioClase;
import com.spartangym.clase.repository.ClaseRepository;
import com.spartangym.clase.repository.HorarioClaseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ClaseService {

    private static final Logger log = LoggerFactory.getLogger(ClaseService.class);

    private final ClaseRepository claseRepository;
    private final HorarioClaseRepository horarioRepository;

    public ClaseService(
            ClaseRepository claseRepository,
            HorarioClaseRepository horarioRepository
    ) {
        this.claseRepository = claseRepository;
        this.horarioRepository = horarioRepository;
    }

    public List<ClaseDTO> listarClases() {
        List<Clase> clases = claseRepository.findAll();
        List<ClaseDTO> respuesta = new ArrayList<>();

        for (Clase clase : clases) {
            respuesta.add(convertirClaseADTO(clase));
        }

        return respuesta;
    }

    public Optional<ClaseDTO> buscarClasePorId(Integer id) {
        Optional<Clase> clase = claseRepository.findById(id);

        if (clase.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirClaseADTO(clase.get()));
    }

    public List<ClaseDTO> buscarPorCategoria(String categoria) {
        List<Clase> clases = claseRepository.findByCategoriaIgnoreCase(categoria);
        List<ClaseDTO> respuesta = new ArrayList<>();

        for (Clase clase : clases) {
            respuesta.add(convertirClaseADTO(clase));
        }

        return respuesta;
    }

    public List<ClaseDTO> buscarPorInstructor(Integer instructorId) {
        List<Clase> clases = claseRepository.findByInstructorId(instructorId);
        List<ClaseDTO> respuesta = new ArrayList<>();

        for (Clase clase : clases) {
            respuesta.add(convertirClaseADTO(clase));
        }

        return respuesta;
    }

    public List<ClaseDTO> buscarPorEstado(String estado) {
        List<Clase> clases = claseRepository.findByEstadoIgnoreCase(estado);
        List<ClaseDTO> respuesta = new ArrayList<>();

        for (Clase clase : clases) {
            respuesta.add(convertirClaseADTO(clase));
        }

        return respuesta;
    }

    public ClaseDTO crearClase(ClaseCreateDTO dto) {
        log.info("CLASE_CREATE_REQUEST nombre={} instructorId={}", dto.getNombre(), dto.getInstructorId());
        Optional<Clase> claseExistente = claseRepository.findByNombreIgnoreCase(dto.getNombre());

        if (claseExistente.isPresent()) {
            throw new IllegalArgumentException("Ya existe una clase con ese nombre");
        }

        Clase clase = new Clase();
        clase.setNombre(dto.getNombre());
        clase.setDescripcion(dto.getDescripcion());
        clase.setCategoria(dto.getCategoria());
        clase.setInstructorId(dto.getInstructorId());
        clase.setCapacidadMaxima(dto.getCapacidadMaxima());
        clase.setCuposDisponibles(dto.getCapacidadMaxima());
        clase.setEstado("ACTIVA");

        Clase guardada = claseRepository.save(clase);

        log.info("CLASE_CREATED claseId={} nombre={}", guardada.getId(), guardada.getNombre());
        return convertirClaseADTO(guardada);
    }

    public Optional<ClaseDTO> actualizarClase(Integer id, ClaseCreateDTO dto) {
        Optional<Clase> claseOpt = claseRepository.findById(id);

        if (claseOpt.isEmpty()) {
            return Optional.empty();
        }

        Clase clase = claseOpt.get();
        clase.setNombre(dto.getNombre());
        clase.setDescripcion(dto.getDescripcion());
        clase.setCategoria(dto.getCategoria());
        clase.setInstructorId(dto.getInstructorId());
        clase.setCapacidadMaxima(dto.getCapacidadMaxima());

        if (clase.getCuposDisponibles() > dto.getCapacidadMaxima()) {
            clase.setCuposDisponibles(dto.getCapacidadMaxima());
        }

        Clase actualizada = claseRepository.save(clase);

        return Optional.of(convertirClaseADTO(actualizada));
    }

    public Optional<ClaseDTO> activarClase(Integer id) {
        Optional<Clase> claseOpt = claseRepository.findById(id);

        if (claseOpt.isEmpty()) {
            return Optional.empty();
        }

        Clase clase = claseOpt.get();
        clase.setEstado("ACTIVA");

        Clase actualizada = claseRepository.save(clase);

        return Optional.of(convertirClaseADTO(actualizada));
    }

    public Optional<ClaseDTO> desactivarClase(Integer id) {
        Optional<Clase> claseOpt = claseRepository.findById(id);

        if (claseOpt.isEmpty()) {
            return Optional.empty();
        }

        Clase clase = claseOpt.get();
        clase.setEstado("INACTIVA");

        Clase actualizada = claseRepository.save(clase);

        return Optional.of(convertirClaseADTO(actualizada));
    }

    public boolean eliminarClase(Integer id) {
        Optional<Clase> clase = claseRepository.findById(id);

        if (clase.isEmpty()) {
            return false;
        }

        claseRepository.deleteById(id);
        return true;
    }

    public Optional<DisponibilidadClaseDTO> obtenerDisponibilidad(Integer id) {
        Optional<Clase> claseOpt = claseRepository.findById(id);

        if (claseOpt.isEmpty()) {
            return Optional.empty();
        }

        Clase clase = claseOpt.get();

        DisponibilidadClaseDTO dto = new DisponibilidadClaseDTO();
        dto.setClaseId(clase.getId());
        dto.setNombreClase(clase.getNombre());
        dto.setCuposDisponibles(clase.getCuposDisponibles());
        dto.setDisponible(
                "ACTIVA".equalsIgnoreCase(clase.getEstado())
                        && clase.getCuposDisponibles() > 0
        );

        return Optional.of(dto);
    }

    public Optional<ClaseDTO> descontarCupo(Integer id) {
        Optional<Clase> claseOpt = claseRepository.findById(id);

        if (claseOpt.isEmpty()) {
            return Optional.empty();
        }

        Clase clase = claseOpt.get();

        if (!"ACTIVA".equalsIgnoreCase(clase.getEstado())) {
            throw new IllegalArgumentException("La clase no está activa");
        }

        if (clase.getCuposDisponibles() <= 0) {
            throw new IllegalArgumentException("La clase no tiene cupos disponibles");
        }

        clase.setCuposDisponibles(clase.getCuposDisponibles() - 1);

        Clase actualizada = claseRepository.save(clase);

        return Optional.of(convertirClaseADTO(actualizada));
    }

    public Optional<ClaseDTO> liberarCupo(Integer id) {
        Optional<Clase> claseOpt = claseRepository.findById(id);

        if (claseOpt.isEmpty()) {
            return Optional.empty();
        }

        Clase clase = claseOpt.get();

        if (clase.getCuposDisponibles() < clase.getCapacidadMaxima()) {
            clase.setCuposDisponibles(clase.getCuposDisponibles() + 1);
        }

        Clase actualizada = claseRepository.save(clase);

        return Optional.of(convertirClaseADTO(actualizada));
    }

    public HorarioClaseDTO crearHorario(Integer claseId, HorarioClaseCreateDTO dto) {
        Optional<Clase> clase = claseRepository.findById(claseId);

        if (clase.isEmpty()) {
            throw new IllegalArgumentException("La clase indicada no existe");
        }

        if (!dto.getHoraFin().isAfter(dto.getHoraInicio())) {
            throw new IllegalArgumentException("La hora de fin debe ser posterior a la hora de inicio");
        }

        HorarioClase horario = new HorarioClase();
        horario.setClase(clase.get());
        horario.setFecha(dto.getFecha());
        horario.setHoraInicio(dto.getHoraInicio());
        horario.setHoraFin(dto.getHoraFin());
        horario.setSala(dto.getSala());
        horario.setEstado("ACTIVO");

        HorarioClase guardado = horarioRepository.save(horario);

        log.info("CLASE_SCHEDULE_CREATED horarioId={} claseId={}", guardado.getId(), claseId);
        return convertirHorarioADTO(guardado);
    }

    public List<HorarioClaseDTO> listarHorariosPorClase(Integer claseId) {
        List<HorarioClase> horarios = horarioRepository.findByClase_Id(claseId);
        List<HorarioClaseDTO> respuesta = new ArrayList<>();

        for (HorarioClase horario : horarios) {
            respuesta.add(convertirHorarioADTO(horario));
        }

        return respuesta;
    }

    public List<HorarioClaseDTO> listarHorariosPorFecha(LocalDate fecha) {
        List<HorarioClase> horarios = horarioRepository.findByFecha(fecha);
        List<HorarioClaseDTO> respuesta = new ArrayList<>();

        for (HorarioClase horario : horarios) {
            respuesta.add(convertirHorarioADTO(horario));
        }

        return respuesta;
    }

    private ClaseDTO convertirClaseADTO(Clase clase) {
        ClaseDTO dto = new ClaseDTO();
        dto.setId(clase.getId());
        dto.setNombre(clase.getNombre());
        dto.setDescripcion(clase.getDescripcion());
        dto.setCategoria(clase.getCategoria());
        dto.setInstructorId(clase.getInstructorId());
        dto.setCapacidadMaxima(clase.getCapacidadMaxima());
        dto.setCuposDisponibles(clase.getCuposDisponibles());
        dto.setEstado(clase.getEstado());

        return dto;
    }

    private HorarioClaseDTO convertirHorarioADTO(HorarioClase horario) {
        HorarioClaseDTO dto = new HorarioClaseDTO();
        dto.setId(horario.getId());
        dto.setClaseId(horario.getClase().getId());
        dto.setFecha(horario.getFecha());
        dto.setHoraInicio(horario.getHoraInicio());
        dto.setHoraFin(horario.getHoraFin());
        dto.setSala(horario.getSala());
        dto.setEstado(horario.getEstado());

        return dto;
    }
}
