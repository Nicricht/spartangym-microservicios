package com.spartangym.rutinas.client;

import com.spartangym.rutinas.dto.UsuarioDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "spartan-autentificacion")
public interface UsuariosClient {

    @GetMapping("/api/v1/usuarios/{usuarioId}")
    UsuarioDTO buscarPorId(@PathVariable Integer usuarioId);
}
