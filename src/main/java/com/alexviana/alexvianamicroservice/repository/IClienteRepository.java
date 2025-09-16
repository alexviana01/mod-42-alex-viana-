// src/main/java/com/alexviana/alexvianamicroservice/repository/IClienteRepository.java
package com.alexviana.alexvianamicroservice.repository;

import com.alexviana.alexvianamicroservice.domain.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositório para a entidade Cliente.
 * Estende MongoRepository para fornecer operações CRUD básicas e busca paginada.
 *
 * @Repository: Marca a interface como um componente de repositório Spring.
 * <Cliente, String>: Define que o repositório é para a entidade Cliente e que seu ID é do tipo String.
 */
@Repository
public interface IClienteRepository extends MongoRepository<Cliente, String>{

    /**
     * Busca um cliente pelo seu CPF.
     * O Spring Data JPA/MongoDB deriva a query automaticamente a partir do nome do método.
     *
     * @param cpf O CPF do cliente a ser buscado.
     * @return Um Optional contendo o Cliente, se encontrado, ou vazio.
     */
    Optional<Cliente> findByCpf(Long cpf);
}