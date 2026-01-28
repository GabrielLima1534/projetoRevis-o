package com.senai.pet.Repository;

import com.senai.pet.DTO.PetDTO;
import com.senai.pet.entity.Pet;
import org.springframework.stereotype.Service;

@Service
public class PetService {

    private PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public String salvar(PetDTO dto) {
        Pet pet = new Pet(dto.getIdade(), dto.getNome(), dto.getPorte(), dto.getTipo(), dto.getRaca());

        return "salvo raça";
    }
}
