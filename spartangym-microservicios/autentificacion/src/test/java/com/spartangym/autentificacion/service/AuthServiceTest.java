package com.spartangym.autentificacion.service;

import com.spartangym.autentificacion.dto.LoginDTO;
import com.spartangym.autentificacion.dto.RegisterDTO;
import com.spartangym.autentificacion.model.Rol;
import com.spartangym.autentificacion.model.Usuario;
import com.spartangym.autentificacion.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UsuarioRepository repository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private AuthService service;

    @Test
    void registrarCifraPasswordYAsignaRolSocio() {
        RegisterDTO dto = registro();
        when(repository.existsByEmailIgnoreCase(dto.getEmail())).thenReturn(false);
        when(passwordEncoder.encode("Clave123")).thenReturn("HASH");
        when(repository.save(any(Usuario.class))).thenAnswer(invocation -> {
            Usuario usuario = invocation.getArgument(0);
            usuario.setId(1);
            return usuario;
        });

        var resultado = service.registrar(dto);

        assertEquals(1, resultado.getId());
        assertEquals(Rol.SOCIO, resultado.getRol());
    }

    @Test
    void registrarRechazaEmailDuplicado() {
        RegisterDTO dto = registro();
        when(repository.existsByEmailIgnoreCase(dto.getEmail())).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> service.registrar(dto));
    }

    @Test
    void loginValidaEstadoYPassword() {
        LoginDTO dto = new LoginDTO();
        dto.setEmail("ana@correo.cl");
        dto.setPassword("Clave123");
        Usuario usuario = usuario();
        when(repository.findByEmailIgnoreCase(dto.getEmail())).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("Clave123", "HASH")).thenReturn(true);

        var resultado = service.login(dto);

        assertEquals(1, resultado.getUsuarioId());
        assertNotNull(resultado.getToken());

        usuario.setEstado("INACTIVO");
        assertThrows(IllegalArgumentException.class, () -> service.login(dto));
        usuario.setEstado("ACTIVO");
        when(passwordEncoder.matches("Clave123", "HASH")).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> service.login(dto));
    }

    private RegisterDTO registro() {
        RegisterDTO dto = new RegisterDTO();
        dto.setNombre("Ana");
        dto.setEmail("ana@correo.cl");
        dto.setPassword("Clave123");
        return dto;
    }

    private Usuario usuario() {
        return new Usuario(1, "Ana", "ana@correo.cl", "HASH", Rol.SOCIO, "ACTIVO", LocalDateTime.now());
    }
}
