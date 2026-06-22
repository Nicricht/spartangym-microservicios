package com.spartangym.rutinas.client;

import com.spartangym.rutinas.dto.NotificacionCreateDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "spartan-notificaciones")
public interface NotificacionesClient {

    @PostMapping("/api/v1/notificaciones")
    void crear(@RequestBody NotificacionCreateDTO dto);
}
