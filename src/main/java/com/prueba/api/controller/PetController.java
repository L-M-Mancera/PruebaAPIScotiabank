package com.prueba.api.controller;

import com.prueba.api.DTO.PetRequest;
import com.prueba.api.DTO.PetResponse;
import com.prueba.api.entity.Pet;
import com.prueba.api.service.PetService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pet")
public class PetController {

    private final PetService service;

    public PetController(PetService service) {
        this.service = service;
    }

    @GetMapping(path = {"/idPet"})
    public Pet get(@PathVariable Long idPet){
        return service.getPet(idPet);
    }

    @PostMapping
    public PetResponse save(@RequestBody PetRequest req){
        return service.guardarPet(req);
    }

}
