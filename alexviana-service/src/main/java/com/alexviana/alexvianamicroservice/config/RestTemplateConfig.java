// src/main/java/com/alexviana/alexvianamicroservice/config/RestTemplateConfig.java
package com.alexviana.alexvianamicroservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Configuração para fornecer uma instância de RestTemplate no contexto do Spring.
 * O RestTemplate é um cliente HTTP síncrono para consumir APIs REST.
 */
@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}