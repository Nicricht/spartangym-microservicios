package com.spartangym.finanzas.client;

import com.spartangym.finanzas.dto.MembresiaCreateDTO;
import com.spartangym.finanzas.dto.PlanDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "spartan-planes")
public interface PlanesClient {

    @GetMapping("/api/v1/planes/{planId}")
    PlanDTO buscarPlanPorId(@PathVariable Integer planId);

    @PostMapping("/api/v1/membresias")
    void crearMembresia(@RequestBody MembresiaCreateDTO dto);
}
