package com.prueba.api.externo;

import com.prueba.api.DTO.PetRequest;
import com.prueba.api.DTO.PetResponse;
import com.prueba.api.entity.Pet;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.net.URL;

@Component
public class PetApi {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String URL = "https://petstore.swagger.io/v2/";

    public Pet getPetById(Long id){
        return restTemplate.getForObject(URL + "pet/" + id, Pet.class);
    }

    public PetResponse guardarPet(PetRequest request){
        return restTemplate.postForObject(URL + "pet", request, PetResponse.class);
    }

}
