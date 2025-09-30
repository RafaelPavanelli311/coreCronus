package com.startcronus.application.gateway;

import com.startcronus.core.domain.entities.AvailabilityEntity;

import java.util.List;

public interface AvailabilityGateway {

    AvailabilityEntity create(AvailabilityEntity availability);

    // atualiza uma disponibilidade existente
    AvailabilityEntity update(AvailabilityEntity availability);

    // deleta uma disponibilidade pelo ID
    void delete(String availabilityId);

    // busca uma disponibilidade pelo ID
    AvailabilityEntity findById(String availabilityId);

    // verifica se uma disponibilidade existe pelo ID
    boolean existsById(String availabilityId);

    // retorna todas as disponibilidades de um user
    List<AvailabilityEntity> findAllByUserId(String userId);
}
