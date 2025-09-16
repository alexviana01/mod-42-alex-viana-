// src/main/java/com/alexviana/alexvianamicroservice/service/RestUtils.java
package com.alexviana.alexvianamicroservice.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * Utilitário para simplificar chamadas HTTP usando RestTemplate,
 * com logging de requisições e erros.
 */
@Component
@Slf4j // Lombok: Adiciona um logger.
public class RestUtils {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    @Autowired
    public RestUtils(RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    /**
     * Executa uma requisição HTTP.
     *
     * @param url A URL do endpoint.
     * @param request O objeto RestRequest contendo o método, corpo e cabeçalhos.
     * @param responseType O tipo da classe de resposta esperada.
     * @param uriVariables Variáveis para preencher na URL (ex: Path Variables).
     * @param <T> Tipo da resposta.
     * @return ResponseEntity contendo a resposta.
     */
    public <T> ResponseEntity<T> execute(String url, RestRequest request, Class<T> responseType, Object... uriVariables) {
        logCall(request.getMethod(), url, request.getHttpEntity(), uriVariables);
        long start = System.currentTimeMillis();
        try {
            ResponseEntity<T> exchange = restTemplate.exchange(url, request.getMethod(), request.getHttpEntity(), responseType, uriVariables);
            return exchange;
        } catch(Exception e) {
            logError(request.getMethod(), url, e);
            throw e; // Re-lança a exceção para ser tratada pelo RestExceptionHandler.
        } finally {
            logElapsed(request.getMethod(), url, start);
        }
    }

    private void logCall(HttpMethod method, String url, HttpEntity<?> httpEntity, Object[] uriVariables) {
        HttpHeaders headers = null;
        Object body = null;
        if (httpEntity != null) {
            headers = httpEntity.getHeaders();
            body = httpEntity.getBody();
        }

        log.debug("EXECUTANDO ENDPOINT COM {} NA URL: {}, PARAMETERS: {}, HEADERS: {} E BODY: {}", method, url, uriVariables, asJSON(headers), asJSON(body));
    }

    private void logError(HttpMethod method, String url, Exception e) {
        log.error("ERRO NO ENDPOINT COM {} NA URL: {} - {}", method, url, e.getMessage());
    }

    private void logElapsed(HttpMethod method, String url, long start) {
        log.debug("TEMPO DECORRIDO NO ENDPOINT COM {} NA URL: {} - {} ms", method, url, System.currentTimeMillis() - start);
    }

    /**
     * Converte um objeto para JSON.
     */
    protected String asJSON(Object dto) {
        if (dto == null) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(dto);
        } catch (JsonProcessingException e) {
            log.error("ERRO AO CONVERTER OBJETO PARA JSON", e);
            return null;
        }
    }
}