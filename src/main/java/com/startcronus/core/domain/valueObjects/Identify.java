package com.startcronus.core.domain.valueObjects;

import java.util.Objects;
import java.util.UUID;

// record afinal essa classe carrega valores imutaveis
public record Identify(String value) {

    // estamos validando aqui o valor de identify
    public Identify {
        Objects.requireNonNull(value, "O valor de Identify não pode ser vazio");
        if (value.isBlank()) {
            throw new IllegalArgumentException("O valor de Identify não pode estar em branco");

            // valida e taca erro nos desavisados (vapo)
        }
    }

    // é como se fosse uma factory, ela gera um identify com um UUID em string
    public static Identify generate() {
        return new Identify(UUID.randomUUID().toString());
    }
}
