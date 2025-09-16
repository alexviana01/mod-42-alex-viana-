// src/main/java/com/alexviana/alexvianamicroservice/config/OpenAPIConfig.java
package com.alexviana.alexvianamicroservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuração do OpenAPI (Swagger UI) para documentação da API.
 */
@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI customOpenAPI(@Value("${application-version}") String appVersion) {
        return new OpenAPI()
                          .info(new Info()
                          .title("Serviço de Clientes - Alex Viana")
                          .version(appVersion)
                          .description("Microsserviço para gerenciamento de clientes, desenvolvido por Alex Viana como exemplo.")
                          .termsOfService("http://swagger.io/terms/") // Exemplo de termos de serviço
                          .license(new License().name("Apache 2.0").url("http://springdoc.org"))
                          .contact(new Contact().name("Alex Viana").email("alex.viana@example.com")));
    }
}