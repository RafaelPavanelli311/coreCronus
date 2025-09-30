package com.startcronus.application.usecaseimpl;

import com.startcronus.application.gateway.AvailabilityGateway;
import com.startcronus.application.gateway.UserGateway;

public class DeleteAvailabilityUseCaseImpl {

    private final AvailabilityGateway availabilityGateway;
    private final UserGateway userGateway;

    public DeleteAvailabilityUseCaseImpl(AvailabilityGateway availabilityGateway, UserGateway userGateway) {
        this.availabilityGateway = availabilityGateway;
        this.userGateway = userGateway;
    }

    public void execute(String availabilityId, String userId) {
        if (!userGateway.existsById(userId)) {
            throw new IllegalArgumentException("User não encontrado");
        }

        if (!availabilityGateway.existsById(availabilityId)) {
            throw new IllegalArgumentException("Disponibilidade não encontrada");
        }

        availabilityGateway.delete(availabilityId);
    }
}
