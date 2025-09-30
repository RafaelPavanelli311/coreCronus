package com.startcronus.application.usecaseimpl;

import com.startcronus.application.gateway.AvailabilityGateway;
import com.startcronus.application.gateway.UserGateway;
import com.startcronus.core.domain.entities.AvailabilityEntity;

public class CreateAvailabilityUseCaseImpl {


    private final AvailabilityGateway availabilityGateway;
    private final UserGateway userGateway;

    public CreateAvailabilityUseCaseImpl(AvailabilityGateway availabilityGateway, UserGateway userGateway) {
        this.availabilityGateway = availabilityGateway;
        this.userGateway = userGateway;
    }

    public AvailabilityEntity execute(AvailabilityEntity availability, String userId) {
        // validação do usuário
        if (!userGateway.existsById(userId)) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }

        // criar disponibilidade
        return availabilityGateway.create(availability);
    }

}
