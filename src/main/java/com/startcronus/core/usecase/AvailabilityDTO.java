package com.startcronus.core.usecase;

import java.util.Objects;

public class AvailabilityDTO {

    private final String name;

    public AvailabilityDTO(String name) {
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        if (name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
    }

    public String getName() {
        return name;
    }

}
