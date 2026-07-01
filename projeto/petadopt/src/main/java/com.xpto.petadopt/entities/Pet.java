package com.xpto.petadopt.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "pet")
@Data
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String especie;
    private String raca;
    private int idade;

    @Enumerated(EnumType.STRING)
    private StatusPet status = StatusPet.DISPONIVEL;

    // preenchido quando um adotante solicita a adocao
    private String nomeAdotante;
}
