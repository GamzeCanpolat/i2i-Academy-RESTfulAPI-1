package com.i2i.customerapi.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customerOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Customer API")
                        .description("REST API for Customer CRUD Operations")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Gamze Canpolat")
                                .email("gamze@example.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("i2i Academy"));
    }
}