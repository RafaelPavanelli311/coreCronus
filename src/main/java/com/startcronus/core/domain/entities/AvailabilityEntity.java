package com.startcronus.core.domain.entities;

import com.startcronus.core.domain.valueObjects.AvailabilityTag;
import com.startcronus.core.domain.valueObjects.Identify;

import java.util.Objects;

public class AvailabilityEntity {

    // atributos da classe (caracteristicas)
    private final Identify id;
    private final Identify userId;
    private final AvailabilityTag name;

    // criando o construtor da classe AvailabilityEntity
    public AvailabilityEntity(Identify id, Identify userId, AvailabilityTag name) {
        this.id = Objects.requireNonNull(id, "O Id não pode ser vazio");
        this.userId = Objects.requireNonNull(userId, "O UserId não pode ser vazio");
        this.name = Objects.requireNonNull(name, "O nome não pode ser vazio");
    }

    // getters dos atributos
    public String getId() {
        return id.value();
    }

    public String getUserId() {
        return userId.value();
    }

    public String getName() {
        return name.value();
    }

    // para duas AvailabilityEntity serem iguais, todos os atributos tem que "bater", ou seja, id, userId e name
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AvailabilityEntity that)) return false;
        return id.equals(that.id) &&
                userId.equals(that.userId) &&
                name.equals(that.name);
    }

    // gera o codigo hash
    @Override
    public int hashCode() {
        return Objects.hash(id, userId, name);
    }
}
