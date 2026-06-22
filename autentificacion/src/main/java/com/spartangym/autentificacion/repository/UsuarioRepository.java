package com.spartangym.autentificacion.repository;

import com.spartangym.autentificacion.model.Rol;
import com.spartangym.autentificacion.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    List<Usuario> findByRol(Rol rol);

    List<Usuario> findByEstadoIgnoreCase(String estado);
}