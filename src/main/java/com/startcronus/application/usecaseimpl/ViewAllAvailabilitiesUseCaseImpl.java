package com.startcronus.application.usecaseimpl;

import com.startcronus.application.gateway.AvailabilityGateway;
import com.startcronus.application.gateway.UserGateway;
import com.startcronus.core.domain.entities.AvailabilityEntity;

import java.util.List;

public class ViewAllAvailabilitiesUseCaseImpl {

    private final AvailabilityGateway availabilityGateway;
    private final UserGateway userGateway;

    public ViewAllAvailabilitiesUseCaseImpl(AvailabilityGateway availabilityGateway, UserGateway userGateway) {
        this.availabilityGateway = availabilityGateway;
        this.userGateway = userGateway;
    }

    public List<AvailabilityEntity> execute(String userId) {
        if (!userGateway.existsById(userId)) {
            throw new IllegalArgumentException("User não encontrado");
        }

        return availabilityGateway.findAllByUserId(userId);
    }
}
