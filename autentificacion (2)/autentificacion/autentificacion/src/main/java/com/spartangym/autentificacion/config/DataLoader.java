package com.spartangym.autentificacion.config;

import com.spartangym.autentificacion.model.Rol;
import com.spartangym.autentificacion.model.Usuario;
import com.spartangym.autentificacion.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        crearUsuarioSiNoExiste(
                "Administrador SpartanGym",
                "admin@spartangym.com",
                "123456",
                Rol.ADMIN,
                "ACTIVO"
        );

        crearUsuarioSiNoExiste(
                "Juan Socio",
                "socio@spartangym.com",
                "123456",
                Rol.SOCIO,
                "ACTIVO"
        );

        crearUsuarioSiNoExiste(
                "Carlos Profesor",
                "profesor@spartangym.com",
                "123456",
                Rol.PROFESOR,
                "ACTIVO"
        );

        crearUsuarioSiNoExiste(
                "Ana Recepcionista",
                "recepcion@spartangym.com",
                "123456",
                Rol.RECEPCIONISTA,
                "ACTIVO"
        );

        crearUsuarioSiNoExiste(
                "Pedro Inactivo",
                "inactivo@spartangym.com",
                "123456",
                Rol.SOCIO,
                "INACTIVO"
        );
    }

    private void crearUsuarioSiNoExiste(
            String nombre,
            String email,
            String password,
            Rol rol,
            String estado
    ) {
        if (usuarioRepository.existsByEmailIgnoreCase(email)) {
            return;
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setEmail(email);
        usuario.setPassword(passwordEncoder.encode(password));
        usuario.setRol(rol);
        usuario.setEstado(estado);
        usuario.setFechaCreacion(LocalDateTime.now());

        usuarioRepository.save(usuario);
    }
}