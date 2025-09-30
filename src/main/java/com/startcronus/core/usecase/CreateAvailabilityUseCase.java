package com.startcronus.core.usecase;

import com.startcronus.core.domain.entities.AvailabilityEntity;
import com.startcronus.core.usecase.AvailabilityDTO;

public interface CreateAvailabilityUseCase {

    AvailabilityEntity execute(String authId, AvailabilityDTO availability);
}
