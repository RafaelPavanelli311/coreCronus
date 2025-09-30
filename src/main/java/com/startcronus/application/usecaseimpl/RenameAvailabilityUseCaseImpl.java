package com.startcronus.application.usecaseimpl;

import com.startcronus.application.gateway.AvailabilityGateway;
import com.startcronus.application.gateway.UserGateway;
import com.startcronus.core.domain.entities.AvailabilityEntity;

public class RenameAvailabilityUseCaseImpl {

    private final AvailabilityGateway availabilityGateway;
    private final UserGateway userGateway;

    public RenameAvailabilityUseCaseImpl(AvailabilityGateway availabilityGateway, UserGateway userGateway) {
        this.availabilityGateway = availabilityGateway;
        this.userGateway = userGateway;
    }

    public AvailabilityEntity execute(String availabilityId, String newName, String userId) {
        if (!userGateway.existsById(userId)) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }

        AvailabilityEntity availability = availabilityGateway.findById(availabilityId);
        if (availability == null) {
            throw new IllegalArgumentException("Disponibilidade não encontrada");
        }

        availability.setName(newName);
        return availabilityGateway.update(availability);
    }

}
