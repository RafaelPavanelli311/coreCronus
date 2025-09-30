package com.startcronus.core.usecase;

import com.startcronus.core.usecase.AvailabilityDTO;

public interface RenameAvailabilityUseCase {

    void execute(String authId, String id, AvailabilityDTO availability);

}
