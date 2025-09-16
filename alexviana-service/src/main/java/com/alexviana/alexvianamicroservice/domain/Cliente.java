// src/main/java/com/alexviana/alexvianamicroservice/domain/Cliente.java
package com.alexviana.alexvianamicroservice.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
 * Representa a entidade Cliente no banco de dados MongoDB.
 * Utiliza Lombok para gerar getters, setters, construtores e o builder pattern.
 *
 * @Document: Mapeia esta classe para uma coleção "cliente" no MongoDB.
 * @Schema: Anotações do Swagger para documentação.
 */
@Document(collection = "cliente")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(name="Cliente", description="Dados de um cliente")
public class Cliente {

    @Id // Marca o campo 'id' como o identificador único do documento no MongoDB.
    @Schema(description="Identificador único do cliente")
    private String id;

    @NotNull // Garante que o nome não seja nulo.
    @Size(min = 1, max = 50, message = "O nome deve ter entre 1 e 50 caracteres") // Valida o tamanho do nome.
    @Schema(description="Nome completo do cliente", minLength = 1, maxLength=50, nullable = false)
    private String nome;

    @NotNull // Garante que o CPF não seja nulo.
    @Indexed(unique = true, background = true) // Cria um índice único para o CPF no MongoDB, em segundo plano.
    @Schema(description="CPF do cliente (somente números)", nullable = false)
    private Long cpf; // CPF como Long para facilidade de armazenamento e pesquisa.

    @NotNull // Garante que o telefone não seja nulo.
    @Schema(description="Número de telefone do cliente", nullable = false)
    private Long tel;

    @NotNull // Garante que o email não seja nulo.
    @Size(min = 1, max = 50, message = "O email deve ter entre 1 e 50 caracteres")
    @Indexed(unique = true, background = true) // Índice único para o email.
    @Schema(description="Endereço de email do cliente", minLength = 1, maxLength=50, nullable = false)
    @Pattern(regexp = ".+@.+\..+", message = "Email inválido") // Validação de formato de email.
    private String email;

    @NotNull // Garante que o endereço não seja nulo.
    @Size(min = 1, max = 50, message = "O endereço deve ter entre 1 e 50 caracteres")
    @Schema(description="Endereço do cliente", minLength = 1, maxLength=50, nullable = false)
    private String end;

    @NotNull // Garante que o número residencial não seja nulo.
    @Schema(description="Número residencial", nullable = false)
    private Integer numero;

    @NotNull // Garante que a cidade não seja nula.
    @Size(min = 1, max = 50, message = "A cidade deve ter entre 1 e 50 caracteres")
    @Schema(description="Cidade do cliente", minLength = 1, maxLength=50, nullable = false)
    private String cidade;

    @NotNull // Garante que o estado não seja nulo.
    @Size(min = 1, max = 50, message = "O estado deve ter entre 1 e 50 caracteres")
    @Schema(description="Estado do cliente", minLength = 1, maxLength=50, nullable = false)
    private String estado;
}