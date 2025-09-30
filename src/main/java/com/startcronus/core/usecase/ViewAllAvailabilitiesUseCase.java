package com.startcronus.core.usecase;

import com.startcronus.core.domain.entities.AvailabilityEntity;

import java.util.List;

public interface ViewAllAvailabilitiesUseCase {

    List<AvailabilityEntity> execute(String authId);
}
