package com.spartangym.clase.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI claseOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("SpartanGym - Clase API")
                        .description("Documentacion de endpoints del microservicio de clases.")
                        .version("1.0.0"));
    }
}
