package com.spartangym.autentificacion.service;

import com.spartangym.autentificacion.dto.LoginDTO;
import com.spartangym.autentificacion.dto.LoginResponseDTO;
import com.spartangym.autentificacion.dto.RegisterDTO;
import com.spartangym.autentificacion.dto.UsuarioDTO;
import com.spartangym.autentificacion.model.Rol;
import com.spartangym.autentificacion.model.Usuario;
import com.spartangym.autentificacion.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioDTO registrar(RegisterDTO dto) {
        if (usuarioRepository.existsByEmailIgnoreCase(dto.getEmail())) {
            throw new IllegalArgumentException("El email ya está registrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));

        if (dto.getRol() == null) {
            usuario.setRol(Rol.SOCIO);
        } else {
            usuario.setRol(dto.getRol());
        }

        usuario.setEstado("ACTIVO");
        usuario.setFechaCreacion(LocalDateTime.now());

        Usuario guardado = usuarioRepository.save(usuario);

        return convertirADTO(guardado);
    }

    public LoginResponseDTO login(LoginDTO dto) {
        Usuario usuario = usuarioRepository.findByEmailIgnoreCase(dto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Email o contraseña incorrectos"));

        if (!"ACTIVO".equalsIgnoreCase(usuario.getEstado())) {
            throw new IllegalArgumentException("El usuario se encuentra inactivo");
        }

        boolean passwordCorrecta = passwordEncoder.matches(
                dto.getPassword(),
                usuario.getPassword()
        );

        if (!passwordCorrecta) {
            throw new IllegalArgumentException("Email o contraseña incorrectos");
        }

        String token = generarTokenTemporal();

        return new LoginResponseDTO(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getRol(),
                token
        );
    }

    private String generarTokenTemporal() {
        return UUID.randomUUID().toString();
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
}