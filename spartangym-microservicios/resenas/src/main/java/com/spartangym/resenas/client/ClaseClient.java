package com.spartangym.resenas.client;

import com.spartangym.resenas.dto.ClaseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "spartan-clase")
public interface ClaseClient {

    @GetMapping("/api/v1/clases/{claseId}")
    ClaseDTO buscarPorId(@PathVariable Integer claseId);
}
