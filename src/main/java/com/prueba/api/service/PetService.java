package com.prueba.api.service;

import com.prueba.api.DTO.PetRequest;
import com.prueba.api.DTO.PetResponse;
import com.prueba.api.entity.Pet;
import com.prueba.api.externo.PetApi;
import org.springframework.stereotype.Service;

@Service
public class PetService {

    private final PetApi api;

    public PetService(PetApi api) {
        this.api = api;
    }

    public Pet getPet(Long idPet) {
        Pet pet = api.getPetById(idPet);
        System.out.println("pet obtenido " + pet.getName() + " con el estatus" + pet.getStatus());
        return pet;
    }

    public PetResponse guardarPet(PetRequest petRequest){
        api.guardarPet(petRequest);
        PetResponse response = new PetResponse(petRequest.getName(), petRequest.getStatus());
        System.out.println("pet obtenido " + response.getName() + " con el estatus" + response.getStatus() +
                "la fecha de creacion es: " + response.getDateCreated() + "con el id: " + response.getTransactionId());
        return response;
    }
}
