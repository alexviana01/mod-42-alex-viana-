// src/main/java/com/alexviana/alexvianamicroservice/service/ClienteService.java
package com.alexviana.alexvianamicroservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Collections;

/**
 * Serviço para comunicação com um microsserviço externo de Clientes,
 * utilizado para verificar se um cliente existe.
 * Este é um exemplo, pois este microsserviço é o de cliente,
 * mas ele pode chamar outros serviços de cliente (ex: um legado ou de outro contexto).
 * No contexto do material, este serviço faria uma chamada para si mesmo ou para outro microsserviço de cliente.
 */
@Service
public class ClienteService {

    @Value("${application.clienteService.endpointConsultarCliente:http://localhost:8081/cliente/isCadastrado/{id}}")
    private String urlEndpointConsultarCliente;

    private final RestUtils restUtils;

    @Autowired
    public ClienteService(RestUtils restUtils) {
        this.restUtils = restUtils;
    }

    /**
     * Verifica se um cliente está cadastrado em um serviço externo (ou neste próprio serviço via URL).
     *
     * @param clienteId O ID do cliente a ser verificado.
     * @return true se o cliente estiver cadastrado, false caso contrário.
     */
    public Boolean isClienteCadastrado(String clienteId) {
        RestRequest restRequest = new RestRequest(HttpMethod.GET, null);
        restRequest.setContentType(MediaType.APPLICATION_JSON);
        restRequest.setAcceptable(Collections.singletonList(MediaType.APPLICATION_JSON));
        String urlComParam = urlEndpointConsultarCliente.replace("{id}", clienteId);
        ResponseEntity<Boolean> response = restUtils.execute(urlComParam, restRequest, Boolean.class);
        return response.getBody();
    }
}