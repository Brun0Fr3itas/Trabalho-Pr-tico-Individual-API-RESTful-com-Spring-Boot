package com.biblioteca.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI myOpenAPI() {

        Contact contact = new Contact()
                .name("Bruno da Silva de Sousa Freitas")
                .url("https://github.com/Brun0Fr3itas");

        License license = new License()
                .name("Uso Acadêmico - Trabalho Individual")
                .url("https://github.com/Brun0Fr3itas/Trabalho-Pratico-Individual-API-RESTful-com-Spring-Boot");

        Info info = new Info()
                .title("Biblioteca Inclusiva API")
                .version("1.0")
                .contact(contact)
                .description("API RESTful desenvolvida com Spring Boot e PostgreSQL para gerenciamento de uma Biblioteca Inclusiva")
                .termsOfService("https://github.com/Brun0Fr3itas/Trabalho-Pratico-Individual-API-RESTful-com-Spring-Boot")
                .license(license);

        return new OpenAPI().info(info);
    }
}
