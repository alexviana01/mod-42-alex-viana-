// src/main/java/com/alexviana/alexvianamicroservice/exception/BadRequestException.java
package com.alexviana.alexvianamicroservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exceção customizada para representar erros de requisição inválida (HTTP 400 Bad Request).
 */
@ResponseStatus(HttpStatus.BAD_REQUEST) // Define o status HTTP padrão para esta exceção.
public class BadRequestException extends RuntimeException {

    private static final long serialVersionUID = -7339546357706827674L;

    public BadRequestException(String message) {
        super(message);
    }
}