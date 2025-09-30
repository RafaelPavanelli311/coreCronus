package com.startcronus.core.domain.valueObjects;

import com.startcronus.core.domain.exceptions.IllegalAvailabilityTagException;

import java.util.Objects;

// record, afinal ela carrega valores imutaveis
public record AvailabilityTag(String value) {

    // validamos os dados aqui antes de criar eles, neste caso estamos validando a AvailabilityTag
    public AvailabilityTag {
        Objects.requireNonNull(value, "A Tag não pode ser vazia");
        validate(value);
    }

    // nossas regras de negócio, onde a tag nao pode ser vazia tampouco exceder 50 caracteres
    private static void validate(String value) {
        if (value.isBlank()) {
            throw new IllegalAvailabilityTagException("Tag de disponibilidade não pode ser vazia");
        }
        if (value.length() > 50) {
            throw new IllegalAvailabilityTagException("Tag de disponibilidade excede o valor máximo de 50 caracteres");
        }
    }
}
