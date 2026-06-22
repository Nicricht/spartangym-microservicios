package com.spartangym.asistencia.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI asistenciaOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("SpartanGym - Asistencia API")
                        .description("Documentacion de endpoints del microservicio de asistencia.")
                        .version("1.0.0"));
    }
}
