package com.startcronus.core.domain.factory;

import com.startcronus.core.domain.entities.AvailabilityEntity;
import com.startcronus.core.domain.valueObjects.AvailabilityTag;
import com.startcronus.core.domain.valueObjects.Identify;

public class AvailabilityFactory {

    // construtor privado
    private AvailabilityFactory() {
    }

    // recebe os valores de id, userid e name e "envolve" esses valores nos respectivos ValueObjects
    public static AvailabilityEntity create(String id, String userId, String name) {
        return new AvailabilityEntity(
                new Identify(id),
                new Identify(userId),
                new AvailabilityTag(name)
        );
    }

    // a fabrica em si, onde o metodo e usado para criar uma entidade nova que nao tem Id definido
    public static AvailabilityEntity create(String userId, String name) {
        return new AvailabilityEntity(
                Identify.generate(),
                new Identify(userId),
                new AvailabilityTag(name)
        );
    }
}
