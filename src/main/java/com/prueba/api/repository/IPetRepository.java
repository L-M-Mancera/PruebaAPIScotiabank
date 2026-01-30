package com.prueba.api.repository;

import com.prueba.api.entity.Pet;

public interface IPetRepository {

    Pet findById(Long id);
}
