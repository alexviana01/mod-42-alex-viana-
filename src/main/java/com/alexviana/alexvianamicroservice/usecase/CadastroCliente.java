// src/main/java/com/alexviana/alexvianamicroservice/usecase/CadastroCliente.java
package com.alexviana.alexvianamicroservice.usecase;

import com.alexviana.alexvianamicroservice.domain.Cliente;
import com.alexviana.alexvianamicroservice.repository.IClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.validation.Valid;

/**
 * Usecase (Serviço de Negócio) para operações de cadastro e manipulação de Clientes.
 *
 * @Service: Marca a classe como um componente de serviço Spring.
 */
@Service
public class CadastroCliente {

    private final IClienteRepository clienteRepository;

    @Autowired // Injeção de dependência do repositório.
    public CadastroCliente(IClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    /**
     * Cadastra um novo cliente no sistema.
     *
     * @param cliente O objeto Cliente a ser cadastrado, com validações (@Valid).
     * @return O cliente cadastrado com o ID gerado pelo banco de dados.
     */
    public Cliente cadastrar(@Valid Cliente cliente) {
        // No caso de MongoDB, o 'insert' é geralmente usado para novos documentos.
        return this.clienteRepository.insert(cliente);
    }

    /**
     * Atualiza os dados de um cliente existente.
     *
     * @param cliente O objeto Cliente com os dados atualizados, incluindo o ID.
     * @return O cliente atualizado.
     */
    public Cliente atualizar(@Valid Cliente cliente) {
        // O 'save' no Spring Data MongoDB insere se o ID não existe ou atualiza se o ID existe.
        return this.clienteRepository.save(cliente);
    }

    /**
     * Remove um cliente pelo seu ID.
     *
     * @param id O ID do cliente a ser removido.
     */
    public void remover(String id) {
        this.clienteRepository.deleteById(id);
    }
}