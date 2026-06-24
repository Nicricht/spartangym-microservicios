package com.spartangym.inventario.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI inventarioOpenAPI() {
        return new OpenAPI()
                .servers(List.of(new Server()
                        .url("/")
                        .description("Servidor actual usado por Swagger o API Gateway")))
                .info(new Info()
                        .title("SpartanGym - Inventario API")
                        .description("Documentacion de endpoints del microservicio de inventario.")
                        .version("1.0.0"));
    }
}
