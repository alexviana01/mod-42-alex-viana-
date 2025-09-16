// src/main/java/com/alexviana/alexvianamicroservice/config/MongoConfig.java
package com.alexviana.alexvianamicroservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

/**
 * Configuração para habilitar os repositórios Spring Data MongoDB.
 * Define o pacote base onde os repositórios devem ser procurados.
 */
@Configuration
@EnableMongoRepositories(basePackages = "com.alexviana.alexvianamicroservice.repository")
public class MongoConfig {
    // A configuração da URI do MongoDB é feita no application.yml,
    // esta classe apenas garante que o Spring procure os repositórios no pacote correto.
}