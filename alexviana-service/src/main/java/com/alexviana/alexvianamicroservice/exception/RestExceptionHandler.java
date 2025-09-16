// src/main/java/com/alexviana/alexvianamicroservice/exception/RestExceptionHandler.java
package com.alexviana.alexvianamicroservice.exception;

import com.alexviana.alexvianamicroservice.errorhandling.ApiError;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpClientErrorException.BadRequest;
import org.springframework.web.client.HttpClientErrorException.NotFound;
import org.springframework.web.client.HttpClientErrorException.UnprocessableEntity;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import javax.validation.ConstraintViolationException;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

/**
 * Manipulador global de exceções para a API REST.
 * Estende ResponseEntityExceptionHandler para centralizar o tratamento de exceções
 * e fornecer respostas HTTP padronizadas.
 *
 * @ControllerAdvice: Permite que esta classe forneça conselhos globalmente a todos os controllers.
 * @Order: Define a ordem de precedência dos conselhos (maior precedência).
 * @Slf4j: Lombok para adicionar um logger (log) à classe.
 */
@Order(Ordered.HIGHEST_PRECEDENCE)
@ControllerAdvice
@Slf4j // Lombok: Cria automaticamente uma instância de Logger chamada 'log'.
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

    /**
     * Lida com MissingServletRequestParameterException.
     * Acionado quando um parâmetro de requisição 'required' está faltando.
     */
    @Override
    protected ResponseEntity<Object> handleMissingServletRequestParameter(
            MissingServletRequestParameterException ex, HttpHeaders headers,
            HttpStatus status, WebRequest request) {
        String error = ex.getParameterName() + " parâmetro está faltando";
        ApiError apiError = new ApiError(BAD_REQUEST);
        apiError.setMessage(error);
        log.error("Erro de parâmetro faltando: {}", error, ex);
        return buildResponseEntity(apiError);
    }

    /**
     * Lida com HttpMediaTypeNotSupportedException.
     * Acionado quando o tipo de mídia da requisição não é suportado ou o JSON é inválido.
     */
    @Override
    protected ResponseEntity<Object> handleHttpMediaTypeNotSupported(
            HttpMediaTypeNotSupportedException ex,
            HttpHeaders headers,
            HttpStatus status,
            WebRequest request) {
        StringBuilder builder = new StringBuilder();
        builder.append(ex.getContentType());
        builder.append(" tipo de mídia não é suportado. Tipos suportados são ");
        ex.getSupportedMediaTypes().forEach(t -> builder.append(t).append(", "));
        ApiError apiError = new ApiError(HttpStatus.UNSUPPORTED_MEDIA_TYPE);
        apiError.setMessage(builder.substring(0, builder.length() - 2)); // Remove a última vírgula e espaço.
        log.error("Erro de tipo de mídia não suportado: {}", apiError.getMessage(), ex);
        return buildResponseEntity(apiError);
    }

    /**
     * Lida com MethodArgumentNotValidException.
     * Acionado quando um objeto falha na validação @Valid.
     */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatus status,
            WebRequest request) {
        ApiError apiError = new ApiError(BAD_REQUEST);
        apiError.setMessage("Erro de validação");
        apiError.addValidationErrors(ex.getBindingResult().getFieldErrors()); // Adiciona erros de campo.
        apiError.addValidationError(ex.getBindingResult().getGlobalErrors()); // Adiciona erros globais.
        log.error("Erro de validação de argumento: {}", apiError.getMessage(), ex);
        return buildResponseEntity(apiError);
    }

    /**
     * Lida com BindException.
     * Acionado quando há falha no binding de parâmetros, como em um formulário.
     */
    @Override
    protected ResponseEntity<Object> handleBindException(BindException ex, HttpHeaders headers, HttpStatus status,
            WebRequest request) {
        ApiError apiError = new ApiError(BAD_REQUEST);
        apiError.setMessage(ex.getMessage());
        log.error("Erro de binding de dados: {}", apiError.getMessage(), ex);
        return buildResponseEntity(apiError);
    }

    /**
     * Lida com ConstraintViolationException do javax.validation.
     * Acionado quando a validação @Validated falha (ex: em parâmetros de método).
     */
    @ExceptionHandler(ConstraintViolationException.class)
    protected ResponseEntity<Object> handleConstraintViolation(
            ConstraintViolationException ex) {
        ApiError apiError = new ApiError(BAD_REQUEST);
        apiError.setMessage("Erro de validação");
        apiError.addValidationErrors(ex.getConstraintViolations()); // Adiciona as violações de constraint.
        log.error("Erro de violação de constraint: {}", apiError.getMessage(), ex);
        return buildResponseEntity(apiError);
    }

    /**
     * Lida com EntityNotFoundException.
     * Exceção customizada para quando uma entidade não é encontrada.
     */
    @ExceptionHandler(EntityNotFoundException.class)
    protected ResponseEntity<Object> handleEntityNotFound(EntityNotFoundException ex) {
        ApiError apiError = new ApiError(NOT_FOUND);
        apiError.setMessage(ex.getMessage());
        log.warn("Entidade não encontrada: {}", apiError.getMessage(), ex);
        return buildResponseEntity(apiError);
    }

    /**
     * Lida com BadRequestException.
     * Exceção customizada para requisições inválidas.
     */
    @ExceptionHandler(BadRequestException.class)
    protected ResponseEntity<Object> handleBadRequest(BadRequestException ex) {
        ApiError apiError = new ApiError(BAD_REQUEST);
        apiError.setMessage(ex.getMessage());
        log.warn("Requisição inválida: {}", apiError.getMessage(), ex);
        return buildResponseEntity(apiError);
    }

    /**
     * Lida com UnsupportedOperationException.
     * Por exemplo, quando uma operação não é permitida para o estado atual de um recurso.
     */
    @ExceptionHandler(UnsupportedOperationException.class)
    protected ResponseEntity<Object> handleUnsupportedOperationException(UnsupportedOperationException ex) {
        ApiError apiError = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY); // HTTP 422 Unprocessable Entity
        apiError.setMessage(ex.getMessage());
        log.warn("Operação não suportada/processável: {}", apiError.getMessage(), ex);
        return buildResponseEntity(apiError);
    }

    /**
     * Lida com DuplicateKeyException (específico do MongoDB via Spring Data).
     * Acionado quando há tentativa de inserir um documento com uma chave duplicada em um índice único.
     */
    @ExceptionHandler(DuplicateKeyException.class)
    protected ResponseEntity<Object> handleDuplicateKeyException(DuplicateKeyException ex) {
        ApiError apiError = new ApiError(BAD_REQUEST);
        apiError.setMessage("Chave duplicada: Um recurso com este identificador único já existe. " + ex.getMessage());
        log.warn("Erro de chave duplicada no BD: {}", apiError.getMessage(), ex);
        return buildResponseEntity(apiError);
    }

    /**
     * Lida com HttpClientErrorException.NotFound (exceção de cliente Feign/RestTemplate).
     */
    @ExceptionHandler(NotFound.class)
    protected ResponseEntity<Object> handleNotFound(NotFound ex) {
        ApiError apiError = new ApiError(NOT_FOUND);
        apiError.setMessage("Recurso externo não encontrado: " + ex.getMessage());
        log.warn("Recurso externo não encontrado: {}", apiError.getMessage(), ex);
        return buildResponseEntity(apiError);
    }

    /**
     * Lida com HttpClientErrorException.BadRequest (exceção de cliente Feign/RestTemplate).
     */
    @ExceptionHandler(BadRequest.class)
    protected ResponseEntity<Object> handleBadRequest(BadRequest ex) {
        ApiError apiError = new ApiError(BAD_REQUEST);
        apiError.setMessage("Requisição inválida para serviço externo: " + ex.getMessage());
        log.warn("Requisição inválida para serviço externo: {}", apiError.getMessage(), ex);
        return buildResponseEntity(apiError);
    }

    /**
     * Lida com HttpClientErrorException.UnprocessableEntity (exceção de cliente Feign/RestTemplate).
     */
    @ExceptionHandler(UnprocessableEntity.class)
    protected ResponseEntity<Object> handleUnprocessableEntity(UnprocessableEntity ex) {
        ApiError apiError = new ApiError(HttpStatus.UNPROCESSABLE_ENTITY);
        apiError.setMessage("Entidade externa não processável: " + ex.getMessage());
        log.warn("Entidade externa não processável: {}", apiError.getMessage(), ex);
        return buildResponseEntity(apiError);
    }

    /**
     * Método auxiliar para construir o ResponseEntity a partir de um objeto ApiError.
     *
     * @param apiError O objeto ApiError contendo os detalhes do erro.
     * @return ResponseEntity<Object> com o corpo do erro e o status HTTP.
     */
    private ResponseEntity<Object> buildResponseEntity(ApiError apiError) {
        return new ResponseEntity<>(apiError, apiError.getStatus());
    }
}