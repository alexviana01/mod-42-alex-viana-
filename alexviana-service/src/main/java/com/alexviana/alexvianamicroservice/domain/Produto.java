// src/main/java/com/alexviana/alexvianamicroservice/domain/Produto.java
package com.alexviana.alexvianamicroservice.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.math.BigDecimal;

/**
 * Entidade simplificada de Produto, usada aqui para demonstração
 * de comunicação entre microsserviços via Feign Client.
 * Assume que o serviço de Produto terá uma entidade similar.
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Produto {

    private String id;

    @NotNull
    @Size(min = 2, max = 10)
    private String codigo;

    @NotNull
    @Size(min = 1, max = 50)
    private String nome;

    @NotNull
    @Size(min = 1, max = 50)
    private String descricao;

    @NotNull
    private BigDecimal valor;
}