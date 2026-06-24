package com.spartangym.autentificacion.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI autentificacionOpenAPI() {
        return new OpenAPI()
                .servers(List.of(new Server()
                        .url("/")
                        .description("Servidor actual usado por Swagger o API Gateway")))
                .info(new Info()
                        .title("SpartanGym - Autentificacion API")
                        .description("Documentacion de endpoints del microservicio de autentificacion.")
                        .version("1.0.0"));
    }
}
