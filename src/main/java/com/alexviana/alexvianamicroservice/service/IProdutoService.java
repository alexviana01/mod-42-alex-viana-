// src/main/java/com/alexviana/alexvianamicroservice/service/IProdutoService.java
package com.alexviana.alexvianamicroservice.service;

import com.alexviana.alexvianamicroservice.domain.Produto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable; // Corrigido para PathVariable, pois a URL tem /{}
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/**
 * Interface Feign Client para consumir o microsserviço de Produto.
 *
 * @FeignClient: Declara esta interface como um cliente Feign para o serviço "produto".
 *                A URL do serviço é configurada via propriedades (`application.yml`).
 * name = "produto": Nome lógico do serviço, útil para integração com Eureka, por exemplo.
 * url = "${application.produtoService.endpointConsultarProduto}": URL base do serviço de Produto,
 *                                                                buscada das configurações.
 */
@FeignClient(name = "produto", url = "${application.produtoService.endpointConsultarProduto:http://localhost:8082/produto}")
public interface IProdutoService {

    /**
     * Busca um produto pelo seu código no microsserviço de Produto.
     *
     * @RequestMapping: Define o método HTTP, path, tipo de produção e cabeçalhos da requisição.
     * @PathVariable: Mapeia o parâmetro 'codigo' da URL para o parâmetro do método.
     *                O material original usou @RequestParam, mas o path indica @PathVariable.
     * @param codigoProduto O código do produto a ser buscado.
     * @return O objeto Produto.
     */
    @RequestMapping(method = RequestMethod.GET, value = "/{codigo}", produces = "application/json", headers = "application/json")
    Produto buscarProduto(@PathVariable("codigo") String codigoProduto);
}