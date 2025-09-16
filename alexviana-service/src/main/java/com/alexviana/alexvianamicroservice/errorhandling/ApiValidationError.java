// src/main/java/com/alexviana/alexvianamicroservice/errorhandling/ApiValidationError.java
package com.alexviana.alexvianamicroservice.errorhandling;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Representa um erro de validação de campo em uma requisição.
 * Estende ApiSubError para ser parte da lista de sub-erros.
 */
@Data // Lombok: Gera getters, setters, toString, equals e hashCode.
@EqualsAndHashCode(callSuper = false) // Lombok: Gera equals e hashCode, chamando o super.
@AllArgsConstructor // Lombok: Gera construtor com todos os campos.
public class ApiValidationError extends ApiSubError {
    private String object;       // Nome do objeto que falhou a validação.
    private String field;        // Nome do campo que falhou a validação.
    private Object rejectedValue;// O valor rejeitado do campo.
    private String message;      // Mensagem de erro de validação.

    /**
     * Construtor simplificado para erros de validação a nível de objeto (sem campo específico).
     */
    ApiValidationError(String object, String message) {
        this.object = object;
        this.message = message;
    }
}