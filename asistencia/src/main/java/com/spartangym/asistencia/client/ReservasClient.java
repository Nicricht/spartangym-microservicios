package com.spartangym.asistencia.client;

import com.spartangym.asistencia.dto.ReservaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "spartan-reservas")
public interface ReservasClient {

    @GetMapping("/api/v1/reservas/{reservaId}")
    ReservaDTO buscarPorId(@PathVariable Integer reservaId);
}
