package com.spartangym.reservas.client;

import com.spartangym.reservas.dto.DisponibilidadClaseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "spartan-clase")
public interface ClaseClient {

    @GetMapping("/api/v1/clases/{claseId}/disponibilidad")
    DisponibilidadClaseDTO obtenerDisponibilidad(@PathVariable Integer claseId);
}
