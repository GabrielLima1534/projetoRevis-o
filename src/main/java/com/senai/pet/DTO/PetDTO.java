package com.senai.pet.DTO;

import com.senai.pet.entity.Pet;
import com.senai.pet.entity.Porte;
import com.senai.pet.entity.Tipo;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PetDTO {

    @NotBlank

    private String nome;
    private int idade;
    @NotBlank
    private Porte porte;
    @NotBlank
    private Tipo tipo;
    private String raca;

    public PetDTO(Pet pet) {
        this.idade = pet.getIdade();
        this.nome = pet.getNome();
        this.porte = pet.getPorte();
        this.tipo = pet.getTipo();
        this.raca = pet.getRaca();
    }
}
