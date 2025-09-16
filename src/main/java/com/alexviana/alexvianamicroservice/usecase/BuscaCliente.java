// src/main/java/com/alexviana/alexvianamicroservice/usecase/BuscaCliente.java
package com.alexviana.alexvianamicroservice.usecase;

import com.alexviana.alexvianamicroservice.domain.Cliente;
import com.alexviana.alexvianamicroservice.exception.EntityNotFoundException;
import com.alexviana.alexvianamicroservice.repository.IClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Usecase (Serviço de Negócio) para operações de busca e consulta de Clientes.
 *
 * @Service: Marca a classe como um componente de serviço Spring, tornando-a gerenciável pelo container.
 */
@Service
public class BuscaCliente {

    private final IClienteRepository clienteRepository;

    @Autowired // Injeção de dependência do repositório.
    public BuscaCliente(IClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    /**
     * Busca todos os clientes de forma paginada.
     *
     * @param pageable Objeto Pageable para definir a paginação (número da página, tamanho, ordenação).
     * @return Uma página de objetos Cliente.
     */
    public Page<Cliente> buscar(Pageable pageable) {
        return clienteRepository.findAll(pageable);
    }

    /**
     * Busca um cliente pelo seu ID único.
     *
     * @param id O ID do cliente.
     * @return O objeto Cliente correspondente.
     * @throws EntityNotFoundException se o cliente não for encontrado.
     */
    public Cliente buscarPorId(String id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Cliente.class, "id", id));
    }

    /**
     * Verifica se um cliente com o ID especificado está cadastrado.
     *
     * @param id O ID do cliente.
     * @return true se o cliente estiver cadastrado, false caso contrário.
     */
    public Boolean isCadastrado(String id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);
        return cliente.isPresent();
    }

    /**
     * Busca um cliente pelo seu CPF.
     *
     * @param cpf O CPF do cliente.
     * @return O objeto Cliente correspondente.
     * @throws EntityNotFoundException se o cliente não for encontrado.
     */
    public Cliente buscarPorCpf(Long cpf) {
        return clienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new EntityNotFoundException(Cliente.class, "cpf", String.valueOf(cpf)));
    }
}