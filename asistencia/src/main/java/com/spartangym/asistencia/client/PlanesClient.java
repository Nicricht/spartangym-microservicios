package com.spartangym.asistencia.client;

import com.spartangym.asistencia.dto.MembresiaVigenteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "spartan-planes")
public interface PlanesClient {

    @GetMapping("/api/v1/membresias/usuario/{usuarioId}/vigente")
    MembresiaVigenteDTO buscarMembresiaVigente(@PathVariable Integer usuarioId);
}
