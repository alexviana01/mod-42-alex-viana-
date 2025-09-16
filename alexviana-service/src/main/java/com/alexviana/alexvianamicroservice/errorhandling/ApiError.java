// src/main/java/com/alexviana/alexvianamicroservice/errorhandling/ApiError.java
package com.alexviana.alexvianamicroservice.errorhandling;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;

import javax.validation.ConstraintViolation;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Classe para padronizar o formato das respostas de erro da API.
 * Contém o status HTTP, timestamp, mensagem principal, mensagem de debug e uma lista de sub-erros.
 */
@Getter // Lombok: Gera todos os getters.
@Setter // Lombok: Gera todos os setters.
public class ApiError {

    private HttpStatus status; // Status HTTP do erro.
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy hh:mm:ss")
    private LocalDateTime timestamp; // Momento em que o erro ocorreu.
    private String message; // Mensagem principal do erro.
    private String debugMessage; // Mensagem de debug, útil para desenvolvedores.
    private List<ApiSubError> subErrors; // Lista de erros mais específicos, como erros de validação.

    private ApiError() {
        timestamp = LocalDateTime.now(); // Define o timestamp ao criar o objeto.
    }

    public ApiError(HttpStatus status) {
        this(); // Chama o construtor padrão para definir o timestamp.
        this.status = status;
    }

    public ApiError(HttpStatus status, Throwable ex) {
        this();
        this.status = status;
        this.message = "Unexpected error"; // Mensagem padrão para erros inesperados.
        this.debugMessage = ex.getLocalizedMessage(); // Mensagem detalhada da exceção.
    }

    public ApiError(HttpStatus status, String message, Throwable ex) {
        this();
        this.status = status;
        this.message = message;
        this.debugMessage = ex.getLocalizedMessage();
    }

    /**
     * Adiciona um sub-erro à lista. Inicializa a lista se for nula.
     */
    private void addSubError(ApiSubError subError) {
        if (subErrors == null) {
            subErrors = new ArrayList<>();
        }
        subErrors.add(subError);
    }

    /**
     * Cria e adiciona um ApiValidationError para um campo específico.
     */
    private void addValidationError(String object, String field, Object rejectedValue, String message) {
        addSubError(new ApiValidationError(object, field, rejectedValue, message));
    }

    /**
     * Cria e adiciona um ApiValidationError para um objeto (erro global sem campo específico).
     */
    private void addValidationError(String object, String message) {
        addSubError(new ApiValidationError(object, message));
    }

    /**
     * Converte um FieldError do Spring em um ApiValidationError e o adiciona.
     */
    private void addValidationError(FieldError fieldError) {
        this.addValidationError(
                fieldError.getObjectName(),
                fieldError.getField(),
                fieldError.getRejectedValue(),
                fieldError.getDefaultMessage());
    }

    /**
     * Adiciona múltiplos FieldError's do Spring.
     */
    public void addValidationErrors(List<FieldError> fieldErrors) {
        fieldErrors.forEach(this::addValidationError);
    }

    /**
     * Converte um ObjectError do Spring em um ApiValidationError e o adiciona.
     */
    private void addValidationError(ObjectError objectError) {
        this.addValidationError(
                objectError.getObjectName(),
                objectError.getDefaultMessage());
    }

    /**
     * Adiciona múltiplos ObjectError's do Spring.
     */
    public void addValidationError(List<ObjectError> globalErrors) {
        globalErrors.forEach(this::addValidationError);
    }

    /**
     * Converte um ConstraintViolation (de validação JSR) em um ApiValidationError e o adiciona.
     */
    private void addValidationError(ConstraintViolation<?> cv) {
        this.addValidationError(
                cv.getRootBeanClass().getSimpleName(),
                "", // Campo vazio para violações a nível de classe.
                cv.getInvalidValue(),
                cv.getMessage());
    }

    /**
     * Adiciona múltiplos ConstraintViolation's.
     */
    public void addValidationErrors(Set<ConstraintViolation<?>> constraintViolations) {
        constraintViolations.forEach(this::addValidationError);
    }
}