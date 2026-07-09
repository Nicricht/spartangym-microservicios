package com.spartangym.resenas.service;

import com.spartangym.resenas.client.ClaseClient;
import com.spartangym.resenas.client.UsuariosClient;
import com.spartangym.resenas.dto.ClaseDTO;
import com.spartangym.resenas.dto.ResenaCreateDTO;
import com.spartangym.resenas.dto.ResenaDTO;
import com.spartangym.resenas.dto.ResenaUpdateDTO;
import com.spartangym.resenas.dto.UsuarioDTO;
import com.spartangym.resenas.model.Resena;
import com.spartangym.resenas.repository.ResenaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ResenaService {

    private static final Logger log = LoggerFactory.getLogger(ResenaService.class);

    private final ResenaRepository repository;
    private final UsuariosClient usuariosClient;
    private final ClaseClient claseClient;

    public ResenaService(
            ResenaRepository repository,
            UsuariosClient usuariosClient,
            ClaseClient claseClient
    ) {
        this.repository = repository;
        this.usuariosClient = usuariosClient;
        this.claseClient = claseClient;
    }

    public List<ResenaDTO> listar() {
        List<Resena> resenas = repository.findAll();
        List<ResenaDTO> respuesta = new ArrayList<>();

        for (Resena resena : resenas) {
            respuesta.add(convertirADTO(resena));
        }

        return respuesta;
    }

    public Optional<ResenaDTO> buscarPorId(Integer id) {
        Optional<Resena> resena = repository.findById(id);

        if (resena.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirADTO(resena.get()));
    }

    public List<ResenaDTO> buscarPorUsuario(Integer usuarioId) {
        List<Resena> resenas = repository.findByUsuarioId(usuarioId);
        List<ResenaDTO> respuesta = new ArrayList<>();

        for (Resena resena : resenas) {
            respuesta.add(convertirADTO(resena));
        }

        return respuesta;
    }

    public List<ResenaDTO> buscarPorClase(Integer claseId) {
        List<Resena> resenas = repository.findByClaseId(claseId);
        List<ResenaDTO> respuesta = new ArrayList<>();

        for (Resena resena : resenas) {
            respuesta.add(convertirADTO(resena));
        }

        return respuesta;
    }

    public List<ResenaDTO> buscarPorProfesor(Integer profesorId) {
        List<Resena> resenas = repository.findByProfesorId(profesorId);
        List<ResenaDTO> respuesta = new ArrayList<>();

        for (Resena resena : resenas) {
            respuesta.add(convertirADTO(resena));
        }

        return respuesta;
    }

    public List<ResenaDTO> buscarPorTipo(String tipoResena) {
        List<Resena> resenas = repository.findByTipoResenaIgnoreCase(tipoResena);
        List<ResenaDTO> respuesta = new ArrayList<>();

        for (Resena resena : resenas) {
            respuesta.add(convertirADTO(resena));
        }

        return respuesta;
    }

    public List<ResenaDTO> buscarPorEstado(String estado) {
        List<Resena> resenas = repository.findByEstadoIgnoreCase(estado);
        List<ResenaDTO> respuesta = new ArrayList<>();

        for (Resena resena : resenas) {
            respuesta.add(convertirADTO(resena));
        }

        return respuesta;
    }

    public List<ResenaDTO> buscarPorUsuarioYEstado(Integer usuarioId, String estado) {
        List<Resena> resenas = repository.findByUsuarioIdAndEstadoIgnoreCase(usuarioId, estado);
        List<ResenaDTO> respuesta = new ArrayList<>();

        for (Resena resena : resenas) {
            respuesta.add(convertirADTO(resena));
        }

        return respuesta;
    }

    public ResenaDTO crear(ResenaCreateDTO dto) {
        log.info("RESENA_CREATE_REQUEST usuarioId={} tipo={}", dto.getUsuarioId(), dto.getTipoResena());
        String tipo = dto.getTipoResena().toUpperCase();

        validarSocio(dto.getUsuarioId());
        validarTipoResena(tipo);
        validarDatosSegunTipo(tipo, dto.getClaseId(), dto.getProfesorId());

        Resena resena = new Resena();
        resena.setUsuarioId(dto.getUsuarioId());
        resena.setClaseId(dto.getClaseId());
        resena.setProfesorId(dto.getProfesorId());
        resena.setTipoResena(tipo);
        resena.setCalificacion(dto.getCalificacion());
        resena.setComentario(dto.getComentario());
        resena.setEstado("PENDIENTE");
        resena.setFechaCreacion(LocalDateTime.now());
        resena.setFechaActualizacion(null);

        Resena guardada = repository.save(resena);

        log.info("RESENA_CREATED resenaId={} usuarioId={}", guardada.getId(), guardada.getUsuarioId());
        return convertirADTO(guardada);
    }

    public Optional<ResenaDTO> actualizar(Integer id, ResenaUpdateDTO dto) {
        Optional<Resena> resenaOpt = repository.findById(id);

        if (resenaOpt.isEmpty()) {
            return Optional.empty();
        }

        Resena resena = resenaOpt.get();
        resena.setCalificacion(dto.getCalificacion());
        resena.setComentario(dto.getComentario());
        resena.setFechaActualizacion(LocalDateTime.now());

        Resena actualizada = repository.save(resena);

        return Optional.of(convertirADTO(actualizada));
    }

    public Optional<ResenaDTO> publicar(Integer id) {
        Optional<Resena> resenaOpt = repository.findById(id);

        if (resenaOpt.isEmpty()) {
            return Optional.empty();
        }

        Resena resena = resenaOpt.get();
        resena.setEstado("PUBLICADA");
        resena.setFechaActualizacion(LocalDateTime.now());

        Resena actualizada = repository.save(resena);

        return Optional.of(convertirADTO(actualizada));
    }

    public Optional<ResenaDTO> ocultar(Integer id) {
        Optional<Resena> resenaOpt = repository.findById(id);

        if (resenaOpt.isEmpty()) {
            return Optional.empty();
        }

        Resena resena = resenaOpt.get();
        resena.setEstado("OCULTA");
        resena.setFechaActualizacion(LocalDateTime.now());

        Resena actualizada = repository.save(resena);

        return Optional.of(convertirADTO(actualizada));
    }

    public Optional<ResenaDTO> dejarPendiente(Integer id) {
        Optional<Resena> resenaOpt = repository.findById(id);

        if (resenaOpt.isEmpty()) {
            return Optional.empty();
        }

        Resena resena = resenaOpt.get();
        resena.setEstado("PENDIENTE");
        resena.setFechaActualizacion(LocalDateTime.now());

        Resena actualizada = repository.save(resena);

        return Optional.of(convertirADTO(actualizada));
    }

    public boolean eliminar(Integer id) {
        Optional<Resena> resena = repository.findById(id);

        if (resena.isEmpty()) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    private void validarTipoResena(String tipo) {
        if (!"GIMNASIO".equalsIgnoreCase(tipo)
                && !"CLASE".equalsIgnoreCase(tipo)
                && !"PROFESOR".equalsIgnoreCase(tipo)) {
            throw new IllegalArgumentException("El tipo de reseña debe ser GIMNASIO, CLASE o PROFESOR");
        }
    }

    private void validarDatosSegunTipo(String tipo, Integer claseId, Integer profesorId) {
        if ("GIMNASIO".equalsIgnoreCase(tipo)) {
            return;
        }

        if ("CLASE".equalsIgnoreCase(tipo)) {
            if (claseId == null) {
                throw new IllegalArgumentException("Para reseña de tipo CLASE se requiere claseId");
            }

            validarClase(claseId);
            return;
        }

        if ("PROFESOR".equalsIgnoreCase(tipo)) {
            if (profesorId == null) {
                throw new IllegalArgumentException("Para reseña de tipo PROFESOR se requiere profesorId");
            }

            validarProfesor(profesorId);
        }
    }

    private void validarSocio(Integer usuarioId) {
        UsuarioDTO usuario = consultarUsuario(usuarioId);

        if (!"SOCIO".equalsIgnoreCase(usuario.getRol())) {
            throw new IllegalArgumentException("Solo un usuario con rol SOCIO puede crear reseñas");
        }

        if (!"ACTIVO".equalsIgnoreCase(usuario.getEstado())) {
            throw new IllegalArgumentException("El socio indicado no está activo");
        }
    }

    private void validarProfesor(Integer profesorId) {
        UsuarioDTO usuario = consultarUsuario(profesorId);

        if (!"PROFESOR".equalsIgnoreCase(usuario.getRol())) {
            throw new IllegalArgumentException("El usuario indicado no tiene rol PROFESOR");
        }

        if (!"ACTIVO".equalsIgnoreCase(usuario.getEstado())) {
            throw new IllegalArgumentException("El profesor indicado no está activo");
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
            log.warn("RESENA_USUARIO_REMOTE_ERROR usuarioId={} message={}", usuarioId, ex.getMessage());
            throw new IllegalArgumentException("No se pudo consultar el usuario indicado");
        }
    }

    private void validarClase(Integer claseId) {
        try {
            ClaseDTO clase = claseClient.buscarPorId(claseId);

            if (clase == null) {
                throw new IllegalArgumentException("La clase indicada no existe");
            }

        } catch (Exception ex) {
            log.warn("RESENA_CLASE_REMOTE_ERROR claseId={} message={}", claseId, ex.getMessage());
            throw new IllegalArgumentException("No se pudo consultar la clase indicada");
        }
    }

    private ResenaDTO convertirADTO(Resena resena) {
        ResenaDTO dto = new ResenaDTO();
        dto.setId(resena.getId());
        dto.setUsuarioId(resena.getUsuarioId());
        dto.setClaseId(resena.getClaseId());
        dto.setProfesorId(resena.getProfesorId());
        dto.setTipoResena(resena.getTipoResena());
        dto.setCalificacion(resena.getCalificacion());
        dto.setComentario(resena.getComentario());
        dto.setEstado(resena.getEstado());
        dto.setFechaCreacion(resena.getFechaCreacion());
        dto.setFechaActualizacion(resena.getFechaActualizacion());

        return dto;
    }
}
