package com.spartangym.autentificacion.service;

import com.spartangym.autentificacion.dto.LoginDTO;
import com.spartangym.autentificacion.dto.LoginResponseDTO;
import com.spartangym.autentificacion.dto.RegisterDTO;
import com.spartangym.autentificacion.dto.UsuarioDTO;
import com.spartangym.autentificacion.model.Rol;
import com.spartangym.autentificacion.model.Usuario;
import com.spartangym.autentificacion.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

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
        log.info("AUTH_REGISTER_REQUEST email={}", dto.getEmail());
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

        log.info("AUTH_USER_REGISTERED usuarioId={} email={}", guardado.getId(), guardado.getEmail());
        return convertirADTO(guardado);
    }

    public LoginResponseDTO login(LoginDTO dto) {
        log.info("AUTH_LOGIN_REQUEST email={}", dto.getEmail());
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

        log.info("AUTH_LOGIN_SUCCESS usuarioId={}", usuario.getId());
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
