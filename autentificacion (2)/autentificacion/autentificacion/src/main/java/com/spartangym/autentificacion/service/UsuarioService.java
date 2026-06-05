package com.spartangym.autentificacion.service;

import com.spartangym.autentificacion.dto.CambioRolDTO;
import com.spartangym.autentificacion.dto.UsuarioDTO;
import com.spartangym.autentificacion.dto.UsuarioResumenDTO;
import com.spartangym.autentificacion.dto.UsuarioUpdateDTO;
import com.spartangym.autentificacion.model.Rol;
import com.spartangym.autentificacion.model.Usuario;
import com.spartangym.autentificacion.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<UsuarioDTO> listar() {
        List<Usuario> usuarios = repository.findAll();
        List<UsuarioDTO> respuesta = new ArrayList<>();

        for (Usuario usuario : usuarios) {
            respuesta.add(convertirADTO(usuario));
        }

        return respuesta;
    }

    public Optional<UsuarioDTO> buscarPorId(Integer id) {
        Optional<Usuario> usuario = repository.findById(id);

        if (usuario.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirADTO(usuario.get()));
    }

    public Optional<UsuarioResumenDTO> buscarResumenPorId(Integer id) {
        Optional<Usuario> usuario = repository.findById(id);

        if (usuario.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirAResumenDTO(usuario.get()));
    }

    public Optional<UsuarioDTO> buscarPorEmail(String email) {
        Optional<Usuario> usuario = repository.findByEmailIgnoreCase(email);

        if (usuario.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(convertirADTO(usuario.get()));
    }

    public List<UsuarioDTO> buscarPorRol(Rol rol) {
        List<Usuario> usuarios = repository.findByRol(rol);
        List<UsuarioDTO> respuesta = new ArrayList<>();

        for (Usuario usuario : usuarios) {
            respuesta.add(convertirADTO(usuario));
        }

        return respuesta;
    }

    public List<UsuarioDTO> buscarPorEstado(String estado) {
        List<Usuario> usuarios = repository.findByEstadoIgnoreCase(estado);
        List<UsuarioDTO> respuesta = new ArrayList<>();

        for (Usuario usuario : usuarios) {
            respuesta.add(convertirADTO(usuario));
        }

        return respuesta;
    }

    public Optional<UsuarioDTO> actualizar(Integer id, UsuarioUpdateDTO dto) {
        Optional<Usuario> usuarioOpt = repository.findById(id);

        if (usuarioOpt.isEmpty()) {
            return Optional.empty();
        }

        Usuario usuario = usuarioOpt.get();

        Optional<Usuario> usuarioConEmail = repository.findByEmailIgnoreCase(dto.getEmail());

        if (usuarioConEmail.isPresent() && !usuarioConEmail.get().getId().equals(id)) {
            throw new IllegalArgumentException("El email ya está siendo usado por otro usuario");
        }

        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());

        Usuario actualizado = repository.save(usuario);

        return Optional.of(convertirADTO(actualizado));
    }

    public Optional<UsuarioDTO> cambiarRol(Integer id, CambioRolDTO dto) {
        Optional<Usuario> usuarioOpt = repository.findById(id);

        if (usuarioOpt.isEmpty()) {
            return Optional.empty();
        }

        Usuario usuario = usuarioOpt.get();
        usuario.setRol(dto.getRol());

        Usuario actualizado = repository.save(usuario);

        return Optional.of(convertirADTO(actualizado));
    }

    public Optional<UsuarioDTO> desactivar(Integer id) {
        Optional<Usuario> usuarioOpt = repository.findById(id);

        if (usuarioOpt.isEmpty()) {
            return Optional.empty();
        }

        Usuario usuario = usuarioOpt.get();
        usuario.setEstado("INACTIVO");

        Usuario actualizado = repository.save(usuario);

        return Optional.of(convertirADTO(actualizado));
    }

    public Optional<UsuarioDTO> activar(Integer id) {
        Optional<Usuario> usuarioOpt = repository.findById(id);

        if (usuarioOpt.isEmpty()) {
            return Optional.empty();
        }

        Usuario usuario = usuarioOpt.get();
        usuario.setEstado("ACTIVO");

        Usuario actualizado = repository.save(usuario);

        return Optional.of(convertirADTO(actualizado));
    }

    private UsuarioDTO convertirADTO(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setEmail(usuario.getEmail());
        dto.setRol(usuario.getRol());
        dto.setEstado(usuario.getEstado());
        dto.setFechaCreacion(usuario.getFechaCreacion());

        return dto;
    }

    private UsuarioResumenDTO convertirAResumenDTO(Usuario usuario) {
        UsuarioResumenDTO dto = new UsuarioResumenDTO();
        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setEmail(usuario.getEmail());
        dto.setRol(usuario.getRol());
        dto.setEstado(usuario.getEstado());

        return dto;
    }
}