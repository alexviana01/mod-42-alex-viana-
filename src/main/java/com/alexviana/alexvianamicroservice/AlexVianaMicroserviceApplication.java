// src/main/java/com/alexviana/alexvianamicroservice/AlexVianaMicroserviceApplication.java
package com.alexviana.alexvianamicroservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.openfeign.EnableFeignClients; // Habilita o Feign Client

/**
 * Classe principal da aplicação Alex Viana Microservice.
 * - @SpringBootApplication: Marca esta classe como uma aplicação Spring Boot.
 * - @RefreshScope: Permite que beans configurados com @ConfigurationProperties ou @Value
 *                   sejam atualizados em tempo de execução sem reiniciar a aplicação.
 * - @EnableAutoConfiguration(exclude={DataSourceAutoConfiguration.class}): Exclui a autoconfiguração
 *                                                                        de DataSource, pois estamos usando MongoDB
 *                                                                        e não um banco de dados relacional.
 * - @EnableFeignClients: Habilita a busca por interfaces Feign Client no classpath.
 */
@SpringBootApplication
@RefreshScope
@EnableFeignClients // Adicionado para permitir comunicação entre microsserviços via Feign
@EnableAutoConfiguration(exclude={DataSourceAutoConfiguration.class})
public class AlexVianaMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlexVianaMicroserviceApplication.class, args);
    }

}