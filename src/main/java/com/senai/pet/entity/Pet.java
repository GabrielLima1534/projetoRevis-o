package com.senai.pet.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String nome;
    private int idade;
    private Porte porte;
    private Tipo tipo;
    private String raca;

    public Pet(String raca, Tipo tipo, Porte porte, int idade, String nome) {
        this.raca = raca;
        this.tipo = tipo;
        this.porte = porte;
        this.idade = idade;
        this.nome = nome;
    }


}