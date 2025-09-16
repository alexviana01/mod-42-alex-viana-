// src/main/java/com/alexviana/alexvianamicroservice/exception/EntityNotFoundException.java
package com.alexviana.alexvianamicroservice.exception;

import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

/**
 * Exceção customizada para representar a não localização de uma entidade.
 * Gera uma mensagem amigável com base na entidade e nos parâmetros de busca.
 */
public class EntityNotFoundException extends RuntimeException {

    private static final long serialVersionUID = -5576150444545521612L;

    /**
     * Construtor que recebe a classe da entidade e pares de chave-valor para os parâmetros de busca.
     * Ex: new EntityNotFoundException(Cliente.class, "id", "123", "nome", "Alex");
     */
    public EntityNotFoundException(Class<?> clazz, String... searchParamsMap) {
        super(EntityNotFoundException.generateMessage(clazz.getSimpleName(), toMap(String.class, String.class, searchParamsMap)));
    }

    /**
     * Gera uma mensagem formatada para a exceção.
     *
     * @param entity Nome da entidade.
     * @param searchParams Mapa de parâmetros de busca.
     * @return Mensagem de erro.
     */
    private static String generateMessage(String entity, Map<String, String> searchParams) {
        return StringUtils.capitalize(entity) +
                " não foi encontrado para os parâmetros " +
                searchParams;
    }

    /**
     * Converte um array de pares chave-valor em um Map.
     *
     * @param keyType Tipo da chave.
     * @param valueType Tipo do valor.
     * @param entries Array de pares (key1, value1, key2, value2, ...).
     * @return Um Map construído a partir dos pares.
     * @throws IllegalArgumentException se o número de entradas for ímpar.
     */
    private static <K, V> Map<K, V> toMap(
            Class<K> keyType, Class<V> valueType, Object... entries) {
        if (entries.length % 2 == 1)
            throw new IllegalArgumentException("Entradas inválidas: número de entradas ímpar");
        return IntStream.range(0, entries.length / 2).map(i -> i * 2)
                .collect(HashMap::new,
                        (m, i) -> m.put(keyType.cast(entries[i]), valueType.cast(entries[i + 1])),
                        Map::putAll);
    }
}