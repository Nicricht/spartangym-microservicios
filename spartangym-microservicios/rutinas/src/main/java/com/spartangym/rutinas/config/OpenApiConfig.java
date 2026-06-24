package com.spartangym.rutinas.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI rutinasOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("SpartanGym - Rutinas API")
                        .description("Documentacion de endpoints del microservicio de rutinas.")
                        .version("1.0.0"));
    }
}
