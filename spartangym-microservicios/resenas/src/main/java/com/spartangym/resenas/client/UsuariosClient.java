package com.spartangym.resenas.client;

import com.spartangym.resenas.dto.UsuarioDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "spartan-autentificacion")
public interface UsuariosClient {

    @GetMapping("/api/v1/usuarios/{usuarioId}")
    UsuarioDTO buscarPorId(@PathVariable Integer usuarioId);
}
