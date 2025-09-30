package com.startcronus.core.usecase;

import com.startcronus.core.usecase.AvailabilityDTO;

public interface DeleteAvailabilityUseCase {

    void execute(String authId, String id);

}
