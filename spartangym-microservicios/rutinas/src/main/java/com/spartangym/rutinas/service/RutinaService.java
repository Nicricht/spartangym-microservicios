package com.spartangym.rutinas.service;

import com.spartangym.rutinas.client.NotificacionesClient;
import com.spartangym.rutinas.client.UsuariosClient;
import com.spartangym.rutinas.dto.*;
import com.spartangym.rutinas.model.AsignacionRutina;
import com.spartangym.rutinas.model.Ejercicio;
import com.spartangym.rutinas.model.Rutina;
import com.spartangym.rutinas.model.RutinaEjercicio;
import com.spartangym.rutinas.repository.AsignacionRutinaRepository;
import com.spartangym.rutinas.repository.EjercicioRepository;
import com.spartangym.rutinas.repository.RutinaEjercicioRepository;
import com.spartangym.rutinas.repository.RutinaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RutinaService {

    private static final Logger log = LoggerFactory.getLogger(RutinaService.class);

    private final RutinaRepository rutinaRepository;
    private final EjercicioRepository ejercicioRepository;
    private final RutinaEjercicioRepository rutinaEjercicioRepository;
    private final AsignacionRutinaRepository asignacionRutinaRepository;
    private final UsuariosClient usuariosClient;
    private final NotificacionesClient notificacionesClient;

    public RutinaService(
            RutinaRepository rutinaRepository,
            EjercicioRepository ejercicioRepository,
            RutinaEjercicioRepository rutinaEjercicioRepository,
            AsignacionRutinaRepository asignacionRutinaRepository,
            UsuariosClient usuariosClient,
            NotificacionesClient notificacionesClient
    ) {
        this.rutinaRepository = rutinaRepository;
        this.ejercicioRepository = ejercicioRepository;
        this.rutinaEjercicioRepository = rutinaEjercicioRepository;
        this.asignacionRutinaRepository = asignacionRutinaRepository;
        this.usuariosClient = usuariosClient;
        this.notificacionesClient = notificacionesClient;
    }

    public List<RutinaDTO> listarRutinas() {
        List<Rutina> rutinas = rutinaRepository.findAll();
        List<RutinaDTO> respuesta = new ArrayList<>();

        for (Rutina rutina : rutinas) {
            respuesta.add(convertirRutinaADTO(rutina));
        }

        return respuesta;
    }

    public Optional<RutinaDTO> buscarRutinaPorId(Integer id) {
        Optional<Rutina> rutina = rutinaRepository.findById(id);

        if (rutina.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirRutinaADTO(rutina.get()));
    }

    public List<RutinaDTO> buscarRutinasPorEntrenador(Integer entrenadorId) {
        List<Rutina> rutinas = rutinaRepository.findByEntrenadorId(entrenadorId);
        List<RutinaDTO> respuesta = new ArrayList<>();

        for (Rutina rutina : rutinas) {
            respuesta.add(convertirRutinaADTO(rutina));
        }

        return respuesta;
    }

    public List<RutinaDTO> buscarRutinasPorNivel(String nivel) {
        List<Rutina> rutinas = rutinaRepository.findByNivelIgnoreCase(nivel);
        List<RutinaDTO> respuesta = new ArrayList<>();

        for (Rutina rutina : rutinas) {
            respuesta.add(convertirRutinaADTO(rutina));
        }

        return respuesta;
    }

    public List<RutinaDTO> buscarRutinasPorEstado(String estado) {
        List<Rutina> rutinas = rutinaRepository.findByEstadoIgnoreCase(estado);
        List<RutinaDTO> respuesta = new ArrayList<>();

        for (Rutina rutina : rutinas) {
            respuesta.add(convertirRutinaADTO(rutina));
        }

        return respuesta;
    }

    public RutinaDTO crearRutina(RutinaCreateDTO dto) {
        log.info("RUTINA_CREATE_REQUEST entrenadorId={} nombre={}", dto.getEntrenadorId(), dto.getNombre());
        validarProfesor(dto.getEntrenadorId());

        Rutina rutina = new Rutina();
        rutina.setNombre(dto.getNombre());
        rutina.setObjetivo(dto.getObjetivo());
        rutina.setNivel(dto.getNivel());
        rutina.setEntrenadorId(dto.getEntrenadorId());
        rutina.setEstado("ACTIVA");

        Rutina guardada = rutinaRepository.save(rutina);

        log.info("RUTINA_CREATED rutinaId={} entrenadorId={}", guardada.getId(), guardada.getEntrenadorId());
        return convertirRutinaADTO(guardada);
    }

    public Optional<RutinaDTO> actualizarRutina(Integer id, RutinaCreateDTO dto) {
        Optional<Rutina> rutinaOpt = rutinaRepository.findById(id);

        if (rutinaOpt.isEmpty()) {
            return Optional.empty();
        }

        validarProfesor(dto.getEntrenadorId());

        Rutina rutina = rutinaOpt.get();
        rutina.setNombre(dto.getNombre());
        rutina.setObjetivo(dto.getObjetivo());
        rutina.setNivel(dto.getNivel());
        rutina.setEntrenadorId(dto.getEntrenadorId());

        Rutina actualizada = rutinaRepository.save(rutina);

        return Optional.of(convertirRutinaADTO(actualizada));
    }

    public Optional<RutinaDTO> activarRutina(Integer id) {
        Optional<Rutina> rutinaOpt = rutinaRepository.findById(id);

        if (rutinaOpt.isEmpty()) {
            return Optional.empty();
        }

        Rutina rutina = rutinaOpt.get();
        rutina.setEstado("ACTIVA");

        Rutina actualizada = rutinaRepository.save(rutina);

        return Optional.of(convertirRutinaADTO(actualizada));
    }

    public Optional<RutinaDTO> desactivarRutina(Integer id) {
        Optional<Rutina> rutinaOpt = rutinaRepository.findById(id);

        if (rutinaOpt.isEmpty()) {
            return Optional.empty();
        }

        Rutina rutina = rutinaOpt.get();
        rutina.setEstado("INACTIVA");

        Rutina actualizada = rutinaRepository.save(rutina);

        return Optional.of(convertirRutinaADTO(actualizada));
    }

    public boolean eliminarRutina(Integer id) {
        Optional<Rutina> rutina = rutinaRepository.findById(id);

        if (rutina.isEmpty()) {
            return false;
        }

        rutinaRepository.deleteById(id);
        return true;
    }

    public List<EjercicioDTO> listarEjercicios() {
        List<Ejercicio> ejercicios = ejercicioRepository.findAll();
        List<EjercicioDTO> respuesta = new ArrayList<>();

        for (Ejercicio ejercicio : ejercicios) {
            respuesta.add(convertirEjercicioADTO(ejercicio));
        }

        return respuesta;
    }

    public Optional<EjercicioDTO> buscarEjercicioPorId(Integer id) {
        Optional<Ejercicio> ejercicio = ejercicioRepository.findById(id);

        if (ejercicio.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirEjercicioADTO(ejercicio.get()));
    }

    public List<EjercicioDTO> buscarEjerciciosPorGrupoMuscular(String grupoMuscular) {
        List<Ejercicio> ejercicios = ejercicioRepository.findByGrupoMuscularIgnoreCase(grupoMuscular);
        List<EjercicioDTO> respuesta = new ArrayList<>();

        for (Ejercicio ejercicio : ejercicios) {
            respuesta.add(convertirEjercicioADTO(ejercicio));
        }

        return respuesta;
    }

    public EjercicioDTO crearEjercicio(EjercicioCreateDTO dto) {
        Ejercicio ejercicio = new Ejercicio();
        ejercicio.setNombre(dto.getNombre());
        ejercicio.setGrupoMuscular(dto.getGrupoMuscular());
        ejercicio.setDescripcion(dto.getDescripcion());
        ejercicio.setEstado("ACTIVO");

        Ejercicio guardado = ejercicioRepository.save(ejercicio);

        return convertirEjercicioADTO(guardado);
    }

    public Optional<EjercicioDTO> actualizarEjercicio(Integer id, EjercicioCreateDTO dto) {
        Optional<Ejercicio> ejercicioOpt = ejercicioRepository.findById(id);

        if (ejercicioOpt.isEmpty()) {
            return Optional.empty();
        }

        Ejercicio ejercicio = ejercicioOpt.get();
        ejercicio.setNombre(dto.getNombre());
        ejercicio.setGrupoMuscular(dto.getGrupoMuscular());
        ejercicio.setDescripcion(dto.getDescripcion());

        Ejercicio actualizado = ejercicioRepository.save(ejercicio);

        return Optional.of(convertirEjercicioADTO(actualizado));
    }

    public Optional<EjercicioDTO> activarEjercicio(Integer id) {
        Optional<Ejercicio> ejercicioOpt = ejercicioRepository.findById(id);

        if (ejercicioOpt.isEmpty()) {
            return Optional.empty();
        }

        Ejercicio ejercicio = ejercicioOpt.get();
        ejercicio.setEstado("ACTIVO");

        Ejercicio actualizado = ejercicioRepository.save(ejercicio);

        return Optional.of(convertirEjercicioADTO(actualizado));
    }

    public Optional<EjercicioDTO> desactivarEjercicio(Integer id) {
        Optional<Ejercicio> ejercicioOpt = ejercicioRepository.findById(id);

        if (ejercicioOpt.isEmpty()) {
            return Optional.empty();
        }

        Ejercicio ejercicio = ejercicioOpt.get();
        ejercicio.setEstado("INACTIVO");

        Ejercicio actualizado = ejercicioRepository.save(ejercicio);

        return Optional.of(convertirEjercicioADTO(actualizado));
    }

    public boolean eliminarEjercicio(Integer id) {
        Optional<Ejercicio> ejercicio = ejercicioRepository.findById(id);

        if (ejercicio.isEmpty()) {
            return false;
        }

        ejercicioRepository.deleteById(id);
        return true;
    }

    public RutinaEjercicioDTO agregarEjercicioARutina(Integer rutinaId, RutinaEjercicioCreateDTO dto) {
        Optional<Rutina> rutina = rutinaRepository.findById(rutinaId);

        if (rutina.isEmpty()) {
            throw new IllegalArgumentException("La rutina indicada no existe");
        }

        Optional<Ejercicio> ejercicio = ejercicioRepository.findById(dto.getEjercicioId());

        if (ejercicio.isEmpty()) {
            throw new IllegalArgumentException("El ejercicio indicado no existe");
        }

        RutinaEjercicio rutinaEjercicio = new RutinaEjercicio();
        rutinaEjercicio.setRutina(rutina.get());
        rutinaEjercicio.setEjercicio(ejercicio.get());
        rutinaEjercicio.setSeries(dto.getSeries());
        rutinaEjercicio.setRepeticiones(dto.getRepeticiones());
        rutinaEjercicio.setDescansoSegundos(dto.getDescansoSegundos());

        RutinaEjercicio guardado = rutinaEjercicioRepository.save(rutinaEjercicio);

        return convertirRutinaEjercicioADTO(guardado);
    }

    public List<RutinaEjercicioDTO> listarEjerciciosDeRutina(Integer rutinaId) {
        List<RutinaEjercicio> detalles = rutinaEjercicioRepository.findByRutina_Id(rutinaId);
        List<RutinaEjercicioDTO> respuesta = new ArrayList<>();

        for (RutinaEjercicio detalle : detalles) {
            respuesta.add(convertirRutinaEjercicioADTO(detalle));
        }

        return respuesta;
    }

    public boolean eliminarEjercicioDeRutina(Integer detalleId) {
        Optional<RutinaEjercicio> detalle = rutinaEjercicioRepository.findById(detalleId);

        if (detalle.isEmpty()) {
            return false;
        }

        rutinaEjercicioRepository.deleteById(detalleId);
        return true;
    }

    public AsignacionRutinaDTO asignarRutina(Integer rutinaId, AsignacionRutinaCreateDTO dto) {
        Optional<Rutina> rutinaOpt = rutinaRepository.findById(rutinaId);

        if (rutinaOpt.isEmpty()) {
            throw new IllegalArgumentException("La rutina indicada no existe");
        }

        Rutina rutina = rutinaOpt.get();

        if (!"ACTIVA".equalsIgnoreCase(rutina.getEstado())) {
            throw new IllegalArgumentException("La rutina no está activa");
        }

        validarSocio(dto.getUsuarioId());

        AsignacionRutina asignacion = new AsignacionRutina();
        asignacion.setRutina(rutina);
        asignacion.setUsuarioId(dto.getUsuarioId());
        asignacion.setFechaAsignacion(LocalDate.now());
        asignacion.setEstado("ACTIVA");

        AsignacionRutina guardada = asignacionRutinaRepository.save(asignacion);
        log.info("RUTINA_ASSIGNED asignacionId={} usuarioId={} rutinaId={}", guardada.getId(), guardada.getUsuarioId(), rutina.getId());

        enviarNotificacion(
                dto.getUsuarioId(),
                "Rutina asignada",
                "Tienes una nueva rutina asignada: " + rutina.getNombre(),
                "SISTEMA"
        );

        return convertirAsignacionADTO(guardada);
    }

    public List<AsignacionRutinaDTO> buscarAsignacionesPorUsuario(Integer usuarioId) {
        List<AsignacionRutina> asignaciones = asignacionRutinaRepository.findByUsuarioId(usuarioId);
        List<AsignacionRutinaDTO> respuesta = new ArrayList<>();

        for (AsignacionRutina asignacion : asignaciones) {
            respuesta.add(convertirAsignacionADTO(asignacion));
        }

        return respuesta;
    }

    public List<AsignacionRutinaDTO> buscarAsignacionesActivasPorUsuario(Integer usuarioId) {
        List<AsignacionRutina> asignaciones =
                asignacionRutinaRepository.findByUsuarioIdAndEstadoIgnoreCase(usuarioId, "ACTIVA");

        List<AsignacionRutinaDTO> respuesta = new ArrayList<>();

        for (AsignacionRutina asignacion : asignaciones) {
            respuesta.add(convertirAsignacionADTO(asignacion));
        }

        return respuesta;
    }

    public Optional<AsignacionRutinaDTO> desactivarAsignacion(Integer id) {
        Optional<AsignacionRutina> asignacionOpt = asignacionRutinaRepository.findById(id);

        if (asignacionOpt.isEmpty()) {
            return Optional.empty();
        }

        AsignacionRutina asignacion = asignacionOpt.get();
        asignacion.setEstado("INACTIVA");

        AsignacionRutina actualizada = asignacionRutinaRepository.save(asignacion);

        return Optional.of(convertirAsignacionADTO(actualizada));
    }

    private void validarProfesor(Integer entrenadorId) {
        UsuarioDTO usuario = consultarUsuario(entrenadorId);

        if (!"PROFESOR".equalsIgnoreCase(usuario.getRol()) && !"ADMIN".equalsIgnoreCase(usuario.getRol())) {
            throw new IllegalArgumentException("El entrenador indicado no tiene rol PROFESOR o ADMIN");
        }

        if (!"ACTIVO".equalsIgnoreCase(usuario.getEstado())) {
            throw new IllegalArgumentException("El entrenador indicado no está activo");
        }
    }

    private void validarSocio(Integer usuarioId) {
        UsuarioDTO usuario = consultarUsuario(usuarioId);

        if (!"SOCIO".equalsIgnoreCase(usuario.getRol())) {
            throw new IllegalArgumentException("El usuario indicado no tiene rol SOCIO");
        }

        if (!"ACTIVO".equalsIgnoreCase(usuario.getEstado())) {
            throw new IllegalArgumentException("El socio indicado no está activo");
        }
    }

    private UsuarioDTO consultarUsuario(Integer usuarioId) {
        try {
            UsuarioDTO usuario = usuariosClient.buscarPorId(usuarioId);

            if (usuario == null) {
                throw new IllegalArgumentException("El usuario indicado no existe");
            }

            return usuario;

        } catch (Exception ex) {
            log.warn("USUARIO_REMOTE_ERROR usuarioId={} message={}", usuarioId, ex.getMessage());
            throw new IllegalArgumentException("No se pudo consultar el usuario indicado");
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

        } catch (Exception ex) {
            log.warn("RUTINA_NOTIFICATION_REMOTE_ERROR usuarioId={} message={}", usuarioId, ex.getMessage());
        }
    }

    private RutinaDTO convertirRutinaADTO(Rutina rutina) {
        RutinaDTO dto = new RutinaDTO();
        dto.setId(rutina.getId());
        dto.setNombre(rutina.getNombre());
        dto.setObjetivo(rutina.getObjetivo());
        dto.setNivel(rutina.getNivel());
        dto.setEntrenadorId(rutina.getEntrenadorId());
        dto.setEstado(rutina.getEstado());

        return dto;
    }

    private EjercicioDTO convertirEjercicioADTO(Ejercicio ejercicio) {
        EjercicioDTO dto = new EjercicioDTO();
        dto.setId(ejercicio.getId());
        dto.setNombre(ejercicio.getNombre());
        dto.setGrupoMuscular(ejercicio.getGrupoMuscular());
        dto.setDescripcion(ejercicio.getDescripcion());
        dto.setEstado(ejercicio.getEstado());

        return dto;
    }

    private RutinaEjercicioDTO convertirRutinaEjercicioADTO(RutinaEjercicio detalle) {
        RutinaEjercicioDTO dto = new RutinaEjercicioDTO();
        dto.setId(detalle.getId());
        dto.setRutinaId(detalle.getRutina().getId());
        dto.setEjercicioId(detalle.getEjercicio().getId());
        dto.setSeries(detalle.getSeries());
        dto.setRepeticiones(detalle.getRepeticiones());
        dto.setDescansoSegundos(detalle.getDescansoSegundos());

        return dto;
    }

    private AsignacionRutinaDTO convertirAsignacionADTO(AsignacionRutina asignacion) {
        AsignacionRutinaDTO dto = new AsignacionRutinaDTO();
        dto.setId(asignacion.getId());
        dto.setRutinaId(asignacion.getRutina().getId());
        dto.setUsuarioId(asignacion.getUsuarioId());
        dto.setFechaAsignacion(asignacion.getFechaAsignacion());
        dto.setEstado(asignacion.getEstado());

        return dto;
    }
}
