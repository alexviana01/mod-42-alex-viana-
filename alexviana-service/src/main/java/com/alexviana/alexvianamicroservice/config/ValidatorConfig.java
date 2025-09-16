// src/main/java/com/alexviana/alexvianamicroservice/config/ValidatorConfig.java
package com.alexviana.alexvianamicroservice.config;

import javax.validation.Validator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

/**
 * Configuração para o validador de beans (JSR-303/349).
 * O Spring Boot já faz grande parte dessa configuração automaticamente,
 * mas esta classe pode ser usada para customizações ou para ser explícita.
 */
@Configuration
public class ValidatorConfig {

    @Bean
    public Validator validatorFactory () {
        // Retorna um LocalValidatorFactoryBean que integra o Bean Validation com o Spring.
        LocalValidatorFactoryBean bean = new LocalValidatorFactoryBean();
        // bean.setValidationMessageSource(messageSource); // Para mensagens de validação customizadas
        return bean;
    }
}