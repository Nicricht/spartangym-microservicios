package com.spartangym.planes.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI planesOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("SpartanGym - Planes API")
                        .description("Documentacion de endpoints del microservicio de planes y membresias.")
                        .version("1.0.0"));
    }
}
