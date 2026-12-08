package com.badr.comptes.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI().info(new Info()
                .title("Micro-service de gestion des comptes bancaires")
                .description("API REST de gestion des comptes (CRUD, filtrage par type)")
                .version("1.0.0")
                .contact(new Contact().name("Badr Sekkat")));
    }
}
